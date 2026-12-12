package ui;

import model.Pet;
import model.PetListener;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.GridLayout;

public class ButtonPanel extends JPanel implements PetListener {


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
    @Override
    public void onPetChanged(Pet pet) {
        updateState(
                pet.isSleeping(),
                pet.needsMedicine()
        );
    }

}

