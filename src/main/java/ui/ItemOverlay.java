package ui;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Random;

public class ItemOverlay extends JPanel {

    private static final int SCALE = 4;       // sprite size factor
    private static final int PET_SIZE = 200;  // must match the size used in PetView
    private static final int MAX_GAP = 60;    // how far from the pet the item may appear
    private static final Random RANDOM = new Random();

    private BufferedImage itemImage;          // already scaled
    private int itemX, itemY;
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

    public void show(String spriteName, String label) {
        hideTimer.stop();

        BufferedImage raw = loadSprite(spriteName);
        this.itemImage = (raw == null) ? null : scale(raw, SCALE);
        this.label = label;

        if (itemImage != null) {
            pickPosition();
        }

        repaint();
        hideTimer.start();
    }

    public void show(String spriteName) {
        show(spriteName, null);
    }

    public void showFeedback(String text) {
        hideTimer.stop();
        this.itemImage = null;
        this.label = text;
        repaint();
        hideTimer.start();
    }

    private static BufferedImage scale(BufferedImage src, int factor) {
        BufferedImage out = new BufferedImage(
                src.getWidth() * factor, src.getHeight() * factor,
                BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = out.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g.drawImage(src, 0, 0, out.getWidth(), out.getHeight(), null);
        g.dispose();
        return out;
    }

    /** Random spot next to the pet, never overlapping it, always inside the panel. */
    private void pickPosition() {
        int w = getWidth();
        int h = getHeight();
        int iw = itemImage.getWidth();
        int ih = itemImage.getHeight();

        Rectangle pet = new Rectangle((w - PET_SIZE) / 2, (h - PET_SIZE) / 2,
                PET_SIZE, PET_SIZE);
        Rectangle nearZone = new Rectangle(pet);
        nearZone.grow(MAX_GAP, MAX_GAP);

        int rangeX = Math.max(1, w - iw + 1);
        int rangeY = Math.max(1, h - ih + 1);

        for (int i = 0; i < 200; i++) {
            Rectangle candidate = new Rectangle(
                    RANDOM.nextInt(rangeX), RANDOM.nextInt(rangeY), iw, ih);

            if (candidate.intersects(nearZone) && !candidate.intersects(pet)) {
                itemX = candidate.x;
                itemY = candidate.y;
                return;
            }
        }

        // fallback: right next to the pet, clamped into the panel
        itemX = Math.max(0, Math.min(pet.x + pet.width, w - iw));
        itemY = Math.max(0, (h - ih) / 2);
    }

    private BufferedImage loadSprite(String name) {
        if (name == null) return null;

        String[] paths = {
                "/food/" + name + ".png",
                "/drinks/" + name + ".png",
                "/medicine/" + name + ".png",
                "/icons/" + name + ".png"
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

        if (itemImage != null) {
            g.drawImage(itemImage, itemX, itemY, this);
        }

        if (label != null) {
            g.setFont(g.getFont().deriveFont(Font.BOLD, 16f));
            FontMetrics fm = g.getFontMetrics();

            int tx, ty;
            if (itemImage != null) {
                tx = itemX + (itemImage.getWidth() - fm.stringWidth(label)) / 2;
                ty = itemY + itemImage.getHeight() + fm.getAscent() + 4;
            } else {
                tx = (getWidth() - fm.stringWidth(label)) / 2;
                ty = getHeight() / 2;
            }
            tx = Math.max(0, Math.min(tx, getWidth() - fm.stringWidth(label)));
            ty = Math.min(ty, getHeight() - 4);

            g.setColor(Color.BLACK);
            g.drawString(label, tx, ty);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(400, 400);
    }

    @Override
    public Dimension getMaximumSize() {
        return new Dimension(Short.MAX_VALUE, Short.MAX_VALUE);
    }
}