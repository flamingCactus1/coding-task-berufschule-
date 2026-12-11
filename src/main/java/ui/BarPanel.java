package ui;

import model.Need;
import model.Pet;
import model.PetListener;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class BarPanel extends JPanel implements PetListener {


    private Need need;
    private int level;
    private BufferedImage barImage;

    public BarPanel(Need need) {
        this.need = need;
        this.level = 4;
        this.barImage = loadBarSprite(need);
        setOpaque(false);
    }

    private BufferedImage loadBarSprite(Need need) {
        String spriteName;

        switch (need) {
            case FOOD:
                spriteName = "hunger";
                break;
            case DRINK:
                spriteName = "thirstiness";
                break;
            case HEART:
                spriteName = "health";
                break;
            case OUTDOOR:
                spriteName = "walk";
                break;
            default:
                spriteName = "hunger";
        }

        try (InputStream is = getClass().getResourceAsStream("/bars/" + spriteName + ".png")) {
            if (is != null) {
                return ImageIO.read(is);
            }
        } catch (IOException e) {
            System.err.println("can not load image: " + spriteName);
            e.printStackTrace();
        }
        return null;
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
        if (barImage != null) {
            double percentage = level / 4.0;
            int barWidth = (int) (barImage.getWidth() * percentage);
            if (barWidth > 0) {
                g.drawImage(barImage.getSubimage(0, 0, barWidth, barImage.getHeight()), 0, 0, null);
            }
        }
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(22, 100);
    }

    @Override
    public void onPetChanged(Pet pet) {
        setLevel(pet.getValue(need));
    }
}