package logic;

import java.util.*;

public class ItemPicker {

    // Maps item types to lists of sprite names, tracks the last picked item, and RND
    private final Map<String, List<String>> itemsByType = new HashMap<>();
    private String lastPickedItem = "";
    private final Random random = new Random();

    public ItemPicker() {
// Populates the map with available sprite names for each category
        itemsByType.put("FOOD", Arrays.asList(
                "apfel", "broetchen", "gruenkohl-full", "kaese-full"
        ));


        itemsByType.put("DRINK", Arrays.asList(
                "aperol-1", "cacao-full", "cappuccino-full", "wasser"
        ));


        itemsByType.put("MEDICINE", Arrays.asList(
                "medicine-1", "medicine-2"
        ));
    }

    // Normalizes category key to uppercase and checks for valid, non-empty list FOOD = food
    public String pick(String type) {
        String key = type.toUpperCase();
        List<String> list = itemsByType.get(key);

        if (list == null || list.isEmpty()) {
            return "";
        }

// If only one item exists in the list, return it immediately to avoid an infinite loop
        if (list.size() == 1) {
            lastPickedItem = list.get(0);
            return lastPickedItem;
        }

// Randomly selects an item, repeating if it matches the previously picked item
        String picked;
        do {
            int index = random.nextInt(list.size());
            picked = list.get(index);
        } while (picked.equals(lastPickedItem));

        lastPickedItem = picked;
        return picked;
    }
}