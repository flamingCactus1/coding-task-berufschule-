package ui;

import model.ItemType;

import java.util.List;
import java.util.Map;
import java.util.Random;

public final class ItemCatalog {

    private static final Random RANDOM = new Random();

    private static final Map<ItemType, List<String>> SPRITES = Map.of(
            ItemType.FOOD, List.of(
                    "apfel", "teilvonapfel", "broetchen", "teilvonbroetchen",
                    "gruenkohl-full", "kaese-full", "kaese-bitten"),
            ItemType.DRINK, List.of(
                    "wasser", "openwasser", "aperol-1", "aperol-2",
                    "cacao-full", "cappuccino-full"),
            ItemType.MEDICINE, List.of(
                    "medicine-1", "medicine-2")
    );

    private ItemCatalog() { }

    public static String random(ItemType type) {
        List<String> list = SPRITES.get(type);
        return list.get(RANDOM.nextInt(list.size()));
    }
}