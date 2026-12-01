import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    public final static int GAME_WIDTH = 768;
    public final static int GAME_HEIGHT = 576;
    private final GameLoop gameLoop = new GameLoop(this);
    private int x = 100;

    public GamePanel() {
        setPreferredSize(new Dimension(
                GAME_WIDTH, GAME_HEIGHT
        ));
        //change later to a real background
        setBackground(Color.BLACK);
        setDoubleBuffered(true);
        setFocusable(true);
    }

    public void startGame() {
        gameLoop.start();
    }

    public void stopGame() {
        gameLoop.stop();
    }

    public void update() {
        x = (x + 2) % getWidth();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        //placeholder for tamagotchi
        g.setColor(Color.ORANGE);
        g.fillRect(x, 200, 48, 48);
    }
}
