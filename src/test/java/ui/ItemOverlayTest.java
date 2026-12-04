package ui;

import org.junit.jupiter.api.Test;
import java.awt.Dimension;
import static org.junit.jupiter.api.Assertions.*;

public class ItemOverlayTest {

    @Test
    void overlayIsTransparentByDefault() {
        ItemOverlay overlay = new ItemOverlay();

        assertFalse(overlay.isOpaque());
    }

    @Test
    void overlayHasCorrectPreferredSize() {
        ItemOverlay overlay = new ItemOverlay();

        Dimension size = overlay.getPreferredSize();
        assertNotNull(size);
        assertEquals(200, size.width);
        assertEquals(200, size.height);
    }

    @Test
    void showMethodDoesNotThrowException() {
        ItemOverlay overlay = new ItemOverlay();

        assertDoesNotThrow(() -> overlay.show("apfel"));
    }

    @Test
    void multipleQuickShowsDoNotThrowException() {
        ItemOverlay overlay = new ItemOverlay();

        assertDoesNotThrow(() -> {
            overlay.show("apfel");
            overlay.show("wasser");
        });
    }
}