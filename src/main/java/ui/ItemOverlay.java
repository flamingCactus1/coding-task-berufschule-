package ui;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class ItemOverlay extends JPanel {

    private BufferedImage itemImage;
    private Timer hideTimer;

    public ItemOverlay() {
        //make tha panel completely transperent
        setOpaque(false);

        // a timer that removes the image for 1.5 sec
        hideTimer = new Timer(1500, e -> {
            itemImage = null;
            repaint();
        });
        //flase to make sure that timer is not infinity =)
        hideTimer.setRepeats(false);
    }


    public void show(String spriteName) {
        //protekt from double click ?
        if (hideTimer.isRunning()) {
            hideTimer.stop();
        }

        itemImage = loadSprite(spriteName);

        repaint();

        hideTimer.start();
    }

    private BufferedImage loadSprite(String name) {
        // search in the folder food or drinks
        String[] paths = {
                "/food/" + name + ".png",
                "/drinks/" + name + ".png",
                "/medicine/" + name + ".png"
        };

        for (String path : paths) {
            try (InputStream is = getClass().getResourceAsStream(path)) {
                if (is != null) {
                    return ImageIO.read(is);
                }
                // If an error occurs while reading the file, ignore it and check the next path
            } catch (IOException ignored) {
            }
        }
        // If the file was not found in any folder, print an error and return null
        System.err.println("Image for overlay not found: " + name);
        return null;
    }

    @Override
    protected void paintComponent(Graphics g) {
        // Cleans the panel surface before rendering the new frame
        super.paintComponent(g);
        if (itemImage != null) {

            int x = (getWidth() - itemImage.getWidth()) / 2;
            int y = (getHeight() - itemImage.getHeight()) / 2;
            // Draws the image centered on the panel using the graphics context
            g.drawImage(itemImage, x, y, this);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(200, 200);
    }
}