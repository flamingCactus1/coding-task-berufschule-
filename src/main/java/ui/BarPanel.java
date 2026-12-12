package ui;

import model.Need;
import model.Pet;
import model.PetListener;
import utils.SpriteLoader;

import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class BarPanel extends JPanel implements PetListener {

    private final Need need;
    private final String folder;
    private int level = 4;

    public BarPanel(Need need) {
        this.need = need;
        this.folder = switch (need) {
            case FOOD -> "hunger";
            case DRINK -> "thirstiness";
            case HEART -> "health";
            case OUTDOOR -> "walk";
        };
        setOpaque(false);
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level >= 1 && level <= 4) {
            this.level = level;
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int percent = level * 25;                       // 1..4 -> 25..100
        BufferedImage img = SpriteLoader.get(
                "bars/" + folder + "/" + folder + "_" + percent);

        // fit into the panel, keep aspect ratio
        double scale = Math.min((double) getWidth() / img.getWidth(),
                (double) getHeight() / img.getHeight());
        int w = (int) (img.getWidth() * scale);
        int h = (int) (img.getHeight() * scale);
        g.drawImage(img, (getWidth() - w) / 2, (getHeight() - h) / 2, w, h, null);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(100, 100);
    }

    @Override
    public void onPetChanged(Pet pet) {
        setLevel(pet.getValue(need));
    }
}