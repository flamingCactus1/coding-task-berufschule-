import controller.GameController;
import model.Need;
import model.Pet;
import model.PetType;
import persistence.data.SavedState;
import persistence.management.AutoSaver;
import persistence.management.SaveManager;
import persistence.management.TimeService;
import utils.Config;
import view.GamePanel;
import view.MainFrame;

import javax.swing.SwingUtilities;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.Instant;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            // 1. load() + restore()
            Pet pet = new Pet();
            Instant lastTick = null;

            SavedState saved = SaveManager.load();
            if (saved != null) {
                Map<Need, Integer> needs = saved.getNeeds() != null ? saved.getNeeds() : Map.of();
                PetType type = saved.getPetType() != null ? saved.getPetType() : PetType.HORSE;

                pet.restore(type, needs, saved.isNeedsMedicine(), saved.isSleeping());
                lastTick = saved.getLastTick();
            }

            TimeService timeService =
                    new TimeService(pet,
                            lastTick,
                            Config.TICK_MINUTES,
                            Config.MAX_TICKS);

            GamePanel panel = new GamePanel(pet);
            GameController controller = new GameController(pet, timeService, panel);

            // 2. autosave on every change
            AutoSaver autoSaver = new AutoSaver(pet, timeService);
            pet.addListener(autoSaver);
            controller.setOnTicksApplied(autoSaver::saveNow);

            MainFrame frame = new MainFrame(panel);

            // 3. save on close
            frame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    controller.stop();
                    autoSaver.saveNow();
                }
            });

            frame.setVisible(true);

            // 4. catchUp() happens inside start()
            controller.start();
        });
    }
}