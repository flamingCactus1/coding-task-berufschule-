package ui;

import org.junit.jupiter.api.Test;
import java.awt.GridLayout;
import static org.junit.jupiter.api.Assertions.*;

public class ButtonPanelTest {

    @Test
    void panelHasAllSixButtons() {
        ButtonPanel panel = new ButtonPanel();

        assertNotNull(panel.getEatButton(), "Кнопка Essen має існувати");
        assertNotNull(panel.getDrinkButton(), "Кнопка Trinken має існувати");
        assertNotNull(panel.getWalkButton(), "Кнопка Rausgehen має існувати");
        assertNotNull(panel.getPetButton(), "Кнопка Streicheln має існувати");
        assertNotNull(panel.getMedicineButton(), "Кнопка Medizin має існувати");
        assertNotNull(panel.getSleepButton(), "Кнопка Tiefschlaf має існувати");
    }

    @Test
    void buttonsHaveCorrectText() {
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

        assertTrue(panel.getLayout() instanceof GridLayout, "Менеджер компонування має бути GridLayout");
        GridLayout layout = (GridLayout) panel.getLayout();
        assertEquals(2, layout.getRows(), "Має бути 2 рядки");
        assertEquals(3, layout.getColumns(), "Має бути 3 стовпчики");
    }
}