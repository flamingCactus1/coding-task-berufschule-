package logic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ItemPickerTest {

    @Test
    void pickReturnsValidFoodItem() {
        ItemPicker picker = new ItemPicker();
        String item = picker.pick("FOOD");
         assertNotNull(item);
        assertFalse(item.isEmpty());
    }

    @Test
    void pickReturnsValidDrinkItem() {
        ItemPicker picker = new ItemPicker();
        String item = picker.pick("DRINK");
        assertNotNull(item);
        assertFalse(item.isEmpty());
    }

    @Test
    void pickReturnsValidMedicineItem() {
        ItemPicker picker = new ItemPicker();
        String item = picker.pick("MEDICINE");
        assertNotNull(item);
        assertFalse(item.isEmpty());
    }

    @Test
    void neverPicksSameItemTwiceInARow() {// check if nothing comming 2 times example  apple apple etc
        ItemPicker picker = new ItemPicker();
        String previous = "";


        for (int i = 0; i < 10; i++) {
            String current = picker.pick("FOOD");
            assertNotEquals(previous, current, "There should never be two identical items in a row!");
            previous = current;
        }
    }
}