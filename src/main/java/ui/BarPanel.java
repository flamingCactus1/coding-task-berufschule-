package ui;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class BarPanel extends JPanel {

    public enum Need {
        HUNGER,
        THIRSTINESS,
        HEALTH,
        WALK
    }

    private Need need;
    private int level;
    private BufferedImage barImage;

    public BarPanel(Need need) {
        this.need = need;
        setLevel(4);
    }

    public void setLevel(int level) {
        if (level >= 1 && level <= 4) {
            this.level = level;
            loadSprite();
            repaint();
        }
    }

    public int getLevel() {
        return level;
    }

    private void loadSprite() {
        String needName = need.name().toLowerCase();
        int percentage = level * 25; // 1 -> 25, 2 -> 50, 3 -> 75, 4 -> 100
        String path = "/bars/" + needName + "/" + needName + "_" + percentage + ".png";

        try (InputStream is = getClass().getResourceAsStream(path)) {
            if (is != null) {
                barImage = ImageIO.read(is);
            } else {
                System.err.println("Картинку не знайдено: " + path);
                barImage = null;
            }
        } catch (IOException e) {
            e.printStackTrace();
            barImage = null;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (barImage != null) {
            g.drawImage(barImage, 0, 0, this);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        if (barImage != null) {
            return new Dimension(barImage.getWidth(), barImage.getHeight());
        }
        return new Dimension(120, 30);
    }
}