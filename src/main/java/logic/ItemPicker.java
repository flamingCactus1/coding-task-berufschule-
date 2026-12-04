package logic;

import java.util.*;

public class ItemPicker {


    private final Map<String, List<String>> itemsByType = new HashMap<>();
    private String lastPickedItem = "";
    private final Random random = new Random();

    public ItemPicker() {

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


    public String pick(String type) {
        String key = type.toUpperCase();
        List<String> list = itemsByType.get(key);

        if (list == null || list.isEmpty()) {
            return "";
        }


        if (list.size() == 1) {
            lastPickedItem = list.get(0);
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