import controller.GameController;
import model.Pet;
import persistence.management.TimeService;
import utils.Config;
import view.GamePanel;

import javax.swing.*;
import java.time.Instant;

public class GameWindow extends JFrame {

    public GameWindow() {

        Pet pet = new Pet();
        TimeService timeService = new TimeService(
                pet,
                null,
                Config.TICK_MINUTES,
                Config.MAX_TICKS);
        GamePanel gamePanel = new GamePanel(pet);
        GameController controller = new GameController(pet, timeService, gamePanel);
        setTitle("Tamagotchi");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        add(gamePanel);
        pack();

        setLocationRelativeTo(null);
        setVisible(true);
        gamePanel.requestFocusInWindow();
        controller.start();
    }
}
