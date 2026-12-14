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
//(Rows / Zeilen2 (Columns / Spalten) 3 (Horizontal Gap / hgap)  5 (Horizontal Gap / hgap) 5
        setLayout(new GridLayout(2, 3, 5, 5));

//6 buttons new
        eatButton = new JButton("Essen");
        drinkButton = new JButton("Trinken");
        walkButton = new JButton("Rausgehen");
        petButton = new JButton("Streicheln");
        medicineButton = new JButton("Medizin");
        sleepButton = new JButton("Tiefschlaf");

//Listener
        eatButton.addActionListener(e -> System.out.println("Geklickt: Essen"));
        drinkButton.addActionListener(e -> System.out.println("Geklickt: Trinken"));
        walkButton.addActionListener(e -> System.out.println("Geklickt: Rausgehen"));
        petButton.addActionListener(e -> System.out.println("Geklickt: Streicheln"));
        medicineButton.addActionListener(e -> System.out.println("Geklickt: Medizin"));
        sleepButton.addActionListener(e -> System.out.println("Geklickt: Tiefschlaf"));

        //add buttons
        add(eatButton);
        add(drinkButton);
        add(walkButton);
        add(petButton);
        add(medicineButton);
        add(sleepButton);

        updateState(false, false);
    }


    public void updateState(boolean sleeping, boolean needsMedicine) {
        // medecine u see only if needsMedicine == true
        medicineButton.setVisible(needsMedicine);

        // if he sleep trun off all buttons and change button sleep to "Aufwecken"
        if (sleeping) {
            eatButton.setEnabled(false);
            drinkButton.setEnabled(false);
            walkButton.setEnabled(false);
            petButton.setEnabled(false);
            medicineButton.setEnabled(false);

            sleepButton.setEnabled(true);
            sleepButton.setText("Aufwecken");
        } else {
            // dont sleep all buttons avalible change back to "Tiefschlaf"
            eatButton.setEnabled(true);
            drinkButton.setEnabled(true);
            walkButton.setEnabled(true);
            petButton.setEnabled(true);
            medicineButton.setEnabled(true);

            sleepButton.setEnabled(true);
            sleepButton.setText("Tiefschlaf");
        }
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

