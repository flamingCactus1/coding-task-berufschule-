package logic;

public class ItemPickerTest {
    public static void main(String[] args) {
        ItemPicker picker = new ItemPicker();

        System.out.println("--- test for FOOD (10 items) ---");
        for (int i = 1; i <= 10; i++) {
            String item = picker.pick("FOOD");
            System.out.println(i + ": " + item);
        }

        System.out.println("\n--- test for DRINK (10 items) ---");
        for (int i = 1; i <= 10; i++) {
            String item = picker.pick("DRINK");
            System.out.println(i + ": " + item);
        }
    }
}