package ui;

import model.Need;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class BarPanel extends JPanel {

// Stores the specific pet need this bar represents (e.g., FOOD, DRINK)
    private Need need;
// Holds the loaded full-size sprite image for this status bar
    private int level;
    private BufferedImage barImage;

    public BarPanel(Need need) {
// Saves the assigned need type to the instance variable
        this.need = need;
        this.level = 4;
// Loads the corresponding sprite image for this specific need
        this.barImage = loadBarSprite(need);
        setOpaque(false);
    }

    private BufferedImage loadBarSprite(Need need) {
        String spriteName;

        switch (need) {
// Maps domain model need enum values to matching resource file names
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
// Opens the image file from resources and reads it into memory
        try (InputStream is = getClass().getResourceAsStream("/bars/" + spriteName + ".png")) {
            if (is != null) {
                return ImageIO.read(is);
            }
        } catch (IOException e) {
            // Logs an error if file reading fails
            System.err.println("can not load image: " + spriteName);
            e.printStackTrace();
        }
// Returns null if the sprite was not found or failed to load
        return null;
    }

// Returns the current level of this status bar (from 1 to 4)
    public int getLevel() {
        return level;
    }

// Returns the current level of this status bar (from 1 to 4)
    public void setLevel(int level) {
        if (level >= 1 && level <= 4) {
            this.level = level;
            repaint();// Requests Swing to re-render the component with the new value
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
// Clears the panel background before drawing
        super.paintComponent(g);
        if (barImage != null) {
// Calculates fill ratio based on the current level (e.g., 2 / 4.0 = 0.50)
            double percentage = level / 4.0;
// Computes visible width proportionally to the full image width
            int barWidth = (int) (barImage.getWidth() * percentage);
// Crops and renders only the filled portion of the sprite
            if (barWidth > 0) {
                g.drawImage(barImage.getSubimage(0, 0, barWidth, barImage.getHeight()), 0, 0, null);
            }
        }
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(22, 100);
    }
}