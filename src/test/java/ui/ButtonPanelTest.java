package ui;

import org.junit.jupiter.api.Test;
import java.awt.GridLayout;
import static org.junit.jupiter.api.Assertions.*;

public class ButtonPanelTest {

    @Test
    void panelHasAllSixButtons() {//check if 6 buttons exist
        ButtonPanel panel = new ButtonPanel();

        assertNotNull(panel.getEatButton(), "Der Essen-Button sollte existieren");
        assertNotNull(panel.getDrinkButton(), "Der Trinken-Button sollte existieren");
        assertNotNull(panel.getWalkButton(), "Der Rausgehen-Button sollte existieren");
        assertNotNull(panel.getPetButton(), "Der Streicheln-Button sollte existieren");
        assertNotNull(panel.getMedicineButton(), "Der Medizin-Button sollte existieren");
        assertNotNull(panel.getSleepButton(), "Der Tiefschlaf-Button sollte existieren");
    }

    @Test
    void buttonsHaveCorrectText() {//check text exp eesen == essen
        ButtonPanel panel = new ButtonPanel();

        assertEquals("Essen", panel.getEatButton().getText());
        assertEquals("Trinken", panel.getDrinkButton().getText());
        assertEquals("Rausgehen", panel.getWalkButton().getText());
        assertEquals("Streicheln", panel.getPetButton().getText());
        assertEquals("Medizin", panel.getMedicineButton().getText());
        assertEquals("Tiefschlaf", panel.getSleepButton().getText());
    }

    @Test
    void layoutIsGridLayoutTwoByThree() {
        ButtonPanel panel = new ButtonPanel();

        assertTrue(panel.getLayout() instanceof GridLayout, "Der Layout-Manager sollte GridLayout sein");
        GridLayout layout = (GridLayout) panel.getLayout();
        assertEquals(2, layout.getRows(), "Es sollten 2 Zeilen sein");
        assertEquals(3, layout.getColumns(), "Es sollten 3 Spalten sein");
    }
}