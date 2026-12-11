import view.GamePanel;

import javax.swing.*;

public class GameWindow extends JFrame {

    public GameWindow() {
        GamePanel gamePanel = new GamePanel();
        setTitle("Tamagotchi");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        add(gamePanel);
        pack();

        setLocationRelativeTo(null);
        setVisible(true);
        gamePanel.requestFocusInWindow();
        gamePanel.startGame();
    }
}
