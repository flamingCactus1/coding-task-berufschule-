package ui;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class ItemOverlay extends JPanel {

    private BufferedImage itemImage;
    private String label;
    private final Timer hideTimer;

    public ItemOverlay() {
        setOpaque(false);

        hideTimer = new Timer(1500, e -> {
            itemImage = null;
            label = null;
            repaint();
        });
        hideTimer.setRepeats(false);
    }

    /** Shows a sprite together with a text label. */
    public void show(String spriteName, String label) {
        hideTimer.stop();
        this.itemImage = loadSprite(spriteName);
        this.label = label;
        repaint();
        hideTimer.start();
    }

    /** Keeps the old signature working. */
    public void show(String spriteName) {
        show(spriteName, null);
    }

    /** Shows only a text message (e.g. "Tiefschlaf" / "Aufgewacht"). */
    public void showFeedback(String text) {
        hideTimer.stop();
        this.itemImage = null;
        this.label = text;
        repaint();
        hideTimer.start();
    }

    private BufferedImage loadSprite(String name) {
        String[] paths = {
                "/food/" + name + ".png",
                "/drinks/" + name + ".png",
                "/medicine/" + name + ".png",
                "/outdoor/" + name + ".png",
                "/heart/" + name + ".png"
        };

        for (String path : paths) {
            try (InputStream is = getClass().getResourceAsStream(path)) {
                if (is != null) {
                    return ImageIO.read(is);
                }
            } catch (IOException ignored) {
            }
        }

        System.err.println("Image for overlay not found: " + name);
        return null;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int imageBottom = getHeight() / 2;

        if (itemImage != null) {
            int x = (getWidth() - itemImage.getWidth()) / 2;
            int y = (getHeight() - itemImage.getHeight()) / 2;
            g.drawImage(itemImage, x, y, this);
            imageBottom = y + itemImage.getHeight();
        }

        if (label != null) {
            g.setFont(g.getFont().deriveFont(Font.BOLD, 16f));
            FontMetrics fm = g.getFontMetrics();
            int tx = (getWidth() - fm.stringWidth(label)) / 2;
            int ty = itemImage != null ? imageBottom + fm.getAscent() + 4
                    : getHeight() / 2;
            g.setColor(Color.BLACK);
            g.drawString(label, tx, ty);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(200, 200);
    }
}