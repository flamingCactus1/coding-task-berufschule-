package ui;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.GridLayout;

public class ButtonPanel extends JPanel {

    private JButton eatButton;
    private JButton drinkButton;
    private JButton walkButton;
    private JButton petButton;
    private JButton medicineButton;
    private JButton sleepButton;

    public ButtonPanel() {

        setLayout(new GridLayout(2, 3, 5, 5));


        eatButton = new JButton("Essen");
        drinkButton = new JButton("Trinken");
        walkButton = new JButton("Rausgehen");
        petButton = new JButton("Streicheln");
        medicineButton = new JButton("Medizin");
        sleepButton = new JButton("Tiefschlaf");


        eatButton.addActionListener(e -> System.out.println("Geklickt: Essen"));
        drinkButton.addActionListener(e -> System.out.println("Geklickt: Trinken"));
        walkButton.addActionListener(e -> System.out.println("Geklickt: Rausgehen"));
        petButton.addActionListener(e -> System.out.println("Geklickt: Streicheln"));
        medicineButton.addActionListener(e -> System.out.println("Geklickt: Medizin"));
        sleepButton.addActionListener(e -> System.out.println("Geklickt: Tiefschlaf"));

        // Додаємо всі кнопки на панель
        add(eatButton);
        add(drinkButton);
        add(walkButton);
        add(petButton);
        add(medicineButton);
        add(sleepButton);
    }


    public JButton getEatButton() {
        return eatButton;
    }

    public JButton getDrinkButton() {
        return drinkButton;
    }

    public JButton getWalkButton() {
        return walkButton;
    }

    public JButton getPetButton() {
        return petButton;
    }

    public JButton getMedicineButton() {
        return medicineButton;
    }

    public JButton getSleepButton() {
        return sleepButton;
    }
}

