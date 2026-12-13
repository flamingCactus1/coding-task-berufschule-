package utils;

import model.ItemType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ItemPickerTest {

    @Test
    void pickReturnsValidFoodItem() {
        String item = ItemPicker.pick(ItemType.FOOD);
         assertNotNull(item);
        assertFalse(item.isEmpty());
    }

    @Test
    void pickReturnsValidDrinkItem() {
        String item = ItemPicker.pick(ItemType.DRINK);
        assertNotNull(item);
        assertFalse(item.isEmpty());
    }

    @Test
    void pickReturnsValidMedicineItem() {
        String item = ItemPicker.pick(ItemType.MEDICINE);
        assertNotNull(item);
        assertFalse(item.isEmpty());
    }

    @Test
    void neverPicksSameItemTwiceInARow() {
        String previous = "";


        for (int i = 0; i < 10; i++) {
            String current = ItemPicker.pick(ItemType.FOOD);
            assertNotEquals(previous, current, "There should never be two identical items in a row!");
            previous = current;
        }
    }
}