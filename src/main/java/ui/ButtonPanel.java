package ui;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.GridLayout;

public class ButtonPanel extends JPanel {
    // Declaration of the six action buttons for pet interaction
    private JButton eatButton;
    private JButton drinkButton;
    private JButton walkButton;
    private JButton petButton;
    private JButton medicineButton;
    private JButton sleepButton;

    public ButtonPanel() {
// Arranges buttons in a grid of 2 rows and 3 columns with 5px gaps
        setLayout(new GridLayout(2, 3, 5, 5));

// Initializes each button with its respective German action label
        eatButton = new JButton("Essen");
        drinkButton = new JButton("Trinken");
        walkButton = new JButton("Rausgehen");
        petButton = new JButton("Streicheln");
        medicineButton = new JButton("Medizin");
        sleepButton = new JButton("Tiefschlaf");

// Adds temporary click listeners for testing, logging actions to console
        eatButton.addActionListener(e -> System.out.println("Geklickt: Essen"));
        drinkButton.addActionListener(e -> System.out.println("Geklickt: Trinken"));
        walkButton.addActionListener(e -> System.out.println("Geklickt: Rausgehen"));
        petButton.addActionListener(e -> System.out.println("Geklickt: Streicheln"));
        medicineButton.addActionListener(e -> System.out.println("Geklickt: Medizin"));
        sleepButton.addActionListener(e -> System.out.println("Geklickt: Tiefschlaf"));

// Adds all buttons to the panel in sequential grid order
        add(eatButton);
        add(drinkButton);
        add(walkButton);
        add(petButton);
        add(medicineButton);
        add(sleepButton);
    }

    // Getters allow external controllers to attach game logic and listeners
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

