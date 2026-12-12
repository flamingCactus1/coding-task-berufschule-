package ui;

import model.Need;
import model.Pet;
import model.PetListener;
import utils.SpriteLoader;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class BarPanel extends JPanel implements PetListener {

    private static final int ICON_HEIGHT = 64;

    private final Need need;
    private final String folder;
    private final BarImage barImage = new BarImage();
    private int level = 4;

    public BarPanel(Need need) {
        this.need = need;
        this.folder = switch (need) {
            case FOOD -> "hunger";
            case DRINK -> "thirstiness";
            case HEART -> "health";
            case OUTDOOR -> "walk";
        };

        setLayout(new BorderLayout(0, 0));
        setOpaque(false);

        add(barImage, BorderLayout.CENTER);
        add(createIcon(), BorderLayout.NORTH);
    }

    private JLabel createIcon() {
        String name = switch (need) {
            case FOOD -> "hunger_icon";
            case DRINK -> "durst_icon";
            case OUTDOOR -> "draussen_icon";
            case HEART -> "gesundheit_icon";
        };

        BufferedImage raw = SpriteLoader.get(name);
        int w = Math.max(1, raw.getWidth() * ICON_HEIGHT / raw.getHeight());

        JLabel label = new JLabel(
                new ImageIcon(SpriteLoader.getScaled(name, w, ICON_HEIGHT)));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        return label;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level >= 1 && level <= 4) {
            this.level = level;
            barImage.repaint();
        }
    }

    @Override
    public void onPetChanged(Pet pet) {
        setLevel(pet.getValue(need));
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(100, 100 + ICON_HEIGHT);
    }

    /** Draws the bar sprite for the current level. */
    private class BarImage extends JPanel {

        BarImage() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            int percent = level * 25;
            BufferedImage img = SpriteLoader.get(
                    "bars/" + folder + "/" + folder + "_" + percent);

            // Find the actual visible image boundaries
            int minX = img.getWidth();
            int minY = img.getHeight();
            int maxX = 0;
            int maxY = 0;

            for (int y = 0; y < img.getHeight(); y++) {
                for (int x = 0; x < img.getWidth(); x++) {
                    if ((img.getRGB(x, y) >>> 24) != 0) {
                        minX = Math.min(minX, x);
                        minY = Math.min(minY, y);
                        maxX = Math.max(maxX, x);
                        maxY = Math.max(maxY, y);
                    }
                }
            }

            // Crop transparent pixels
            BufferedImage cropped = img.getSubimage(
                    minX, minY,
                    maxX - minX + 1,
                    maxY - minY + 1
            );

            double scale = Math.min(
                    (double) getWidth() / cropped.getWidth(),
                    (double) getHeight() / cropped.getHeight()
            );

            int w = (int) (cropped.getWidth() * scale);
            int h = (int) (cropped.getHeight() * scale);

            g.drawImage(
                    cropped,
                    (getWidth() - w) / 2,
                    0,
                    w, h,
                    null
            );
        }
    }
}