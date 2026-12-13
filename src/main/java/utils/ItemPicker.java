package utils;

import model.ItemType;

import java.util.*;

public final class ItemPicker {


    private static final Map<ItemType, List<String>> itemsByType = Map.of(
            ItemType.FOOD, List.of(
                    "apfel", "teilvonapfel", "broetchen",
                    "gruenkohl-full", "kaese-full"),
            ItemType.DRINK, List.of(
                    "wasser", "aperol-2", "cacao-full", "cappuccino-full"),
            ItemType.MEDICINE, List.of(
                    "medicine-1", "medicine-2")
    );
    private static String lastPickedItem = "";
    private static final Random random = new Random();



    public static String pick(ItemType type) {
        List<String> list = itemsByType.get(type);

        if (list == null || list.isEmpty()) {
            return "";
        }

        if (list.size() == 1) {
            lastPickedItem = list.getFirst();
            return lastPickedItem;
        }

        String picked;
        do {
            int index = random.nextInt(list.size());
            picked = list.get(index);
        } while (picked.equals(lastPickedItem));

        lastPickedItem = picked;
        return picked;
    }
}