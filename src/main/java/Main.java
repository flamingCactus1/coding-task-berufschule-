import controller.GameController;
import model.Pet;
import persistence.management.TimeService;
import view.GamePanel;
import view.MainFrame;

import javax.swing.SwingUtilities;
import java.time.Instant;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Pet pet = new Pet();

            TimeService timeService = new TimeService(
                    pet,
                    Instant.now(),
                    60,
                    24
            );

            GamePanel panel = new GamePanel(pet);

            GameController controller =
                    new GameController(
                            pet,
                            timeService,
                            panel
                    );

            MainFrame frame = new MainFrame(panel);

            frame.setVisible(true);

            controller.start();
        });
    }
}