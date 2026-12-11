package ui;

import model.Need;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BarPanelTest {

    @Test
    void defaultLevelIsMaxFour() {
        BarPanel panel = new BarPanel(Need.FOOD);
        assertEquals(4, panel.getLevel(), "The starting level of the scale should be 4");
    }

    @Test
    void setLevelUpdatesValueWithinRange() {
        BarPanel panel = new BarPanel(Need.FOOD);

        panel.setLevel(1);
        assertEquals(1, panel.getLevel());

        panel.setLevel(2);
        assertEquals(2, panel.getLevel());

        panel.setLevel(3);
        assertEquals(3, panel.getLevel());

        panel.setLevel(4);
        assertEquals(4, panel.getLevel());
    }

    @Test
    void setLevelIgnoresInvalidValues() {
        BarPanel panel = new BarPanel(Need.FOOD);
        panel.setLevel(3);

        panel.setLevel(0);
        assertEquals(3, panel.getLevel(), "Level 0 should be ignored");

        panel.setLevel(5);
        assertEquals(3, panel.getLevel(), "Level 5 should be ignored");
    }

    @Test
    void allNeedTypesCanBeInstantiated() {
        assertDoesNotThrow(() -> new BarPanel(Need.FOOD));
        assertDoesNotThrow(() -> new BarPanel(Need.DRINK));
        assertDoesNotThrow(() -> new BarPanel(Need.OUTDOOR));
        assertDoesNotThrow(() -> new BarPanel(Need.HEART));
    }
}