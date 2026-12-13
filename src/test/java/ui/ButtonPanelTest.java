package ui;

import org.junit.jupiter.api.Test;
import java.awt.GridLayout;
import static org.junit.jupiter.api.Assertions.*;

public class ButtonPanelTest {

    @Test
    void panelHasAllSixButtons() {
        ButtonPanel panel = new ButtonPanel();
//check if all 6 button != null
        assertNotNull(panel.getEatButton(), "Eat button should exist");
        assertNotNull(panel.getDrinkButton(), "Drink button should exist");
        assertNotNull(panel.getWalkButton(), "Walk button should exist");
        assertNotNull(panel.getPetButton(), "Pet button should exist");
        assertNotNull(panel.getMedicineButton(), "Medicine button should exist");
        assertNotNull(panel.getSleepButton(), "Sleep button should exist");
    }

    @Test
    void buttonsHaveCorrectText() {
        ButtonPanel panel = new ButtonPanel();
//test 4 all lables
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
//test if gridloyout = rows 2 and colums 3
        assertTrue(panel.getLayout() instanceof GridLayout, "Layout manager should be GridLayout");
        GridLayout layout = (GridLayout) panel.getLayout();
        assertEquals(2, layout.getRows(), "Should have 2 rows");
        assertEquals(3, layout.getColumns(), "Should have 3 columns");
    }
}