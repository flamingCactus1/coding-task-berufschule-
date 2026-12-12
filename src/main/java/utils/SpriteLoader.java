package utils;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
public class SpriteLoader {

        private static final Map<String, BufferedImage> cache =
                new HashMap<>();

        private static final Map<String, BufferedImage> scaledCache =
                new HashMap<>();

        private SpriteLoader() {
        }

    private static final String[] FOLDERS = {
            "", "/sprites", "/characters", "/room", "/icons",
            "/food", "/drinks", "/medicine"
    };

    private static BufferedImage load(String name) {
        for (String folder : FOLDERS) {
            URL url = SpriteLoader.class.getResource(folder + "/" + name + ".png");
            if (url != null) {
                try {
                    return ImageIO.read(url);
                } catch (IOException e) {
                    System.err.println(e.getMessage());
                }
            }
        }
        return null;
    }

        public static BufferedImage get(String name) {

            if (cache.containsKey(name)) {
                return cache.get(name);
            }

            BufferedImage image = load(name);

            if (image == null) {
                System.err.println("Sprite fehlt: " + name);
                image = createPlaceholder();
            }

            cache.put(name, image);

            return image;
        }

        public static BufferedImage getScaled(
                String name, int w, int h) {

            String key = name + "_" + w + "x" + h;

            if (scaledCache.containsKey(key)) {
                return scaledCache.get(key);
            }

            BufferedImage scaled = new BufferedImage(
                    w, h, BufferedImage.TYPE_INT_ARGB
            );

            Graphics2D g = scaled.createGraphics();

            g.setRenderingHint(
                    RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR
            );

            g.drawImage(get(name), 0, 0, w, h, null);
            g.dispose();

            scaledCache.put(key, scaled);

            return scaled;
        }

        private static BufferedImage createPlaceholder() {

            BufferedImage image = new BufferedImage(
                    64, 64, BufferedImage.TYPE_INT_ARGB
            );

            Graphics2D g = image.createGraphics();
            g.setColor(Color.MAGENTA);
            g.fillRect(0, 0, 64, 64);
            g.dispose();

            return image;
        }
    }

