import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;


public class GamePanel extends JPanel {
    public final static int GAME_WIDTH = 768;
    public final static int GAME_HEIGHT = 576;
    private final GameLoop gameLoop = new GameLoop(this);
    private int x = 100;

    private BufferedImage background;
    private BufferedImage tamagotchi;

    public GamePanel() {
        setPreferredSize(new Dimension(
                GAME_WIDTH, GAME_HEIGHT
        ));
        background = loadImage("/room/tamagotchi_background_crop.png");
        tamagotchi = loadImage("/characters/katze-1.png");
        setDoubleBuffered(true);
        setFocusable(true);
    }

    private BufferedImage loadImage(String path) {
        try {
            return ImageIO.read(getClass().getResourceAsStream(path));
        } catch (IOException | IllegalArgumentException e) {
            e.printStackTrace();
            return null;
        }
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
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        if (background != null) {
            graphics.drawImage(background, 0, 0, getWidth(), getHeight(), this);
        }

        if (tamagotchi != null) {
            graphics.drawImage(tamagotchi, 400, 300, 128, 128, this);
        }
    }
}
