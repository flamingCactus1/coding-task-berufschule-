package controller;
import model.PetType;
import javax.swing.*;
import view.GamePanel;

public class GameController{

    private GamePanel gamePanel;

    private void setupAnimalSelection() {


        JButton button = gamePanel.getAnimalButton();

        JPopupMenu menu = new JPopupMenu();

        JMenuItem cat = new JMenuItem("Katze");
        JMenuItem dog = new JMenuItem("Hund");
        JMenuItem rabbit = new JMenuItem("Kaninchen");

        cat.addActionListener(e -> pet.setType(PetType.CAT));
        dog.addActionListener(e -> pet.setType(PetType.DOG));
        rabbit.addActionListener(e -> pet.setType(PetType.RABBIT));

        menu.add(cat);
        menu.add(dog);
        menu.add(rabbit);

        button.addActionListener(e ->
                menu.show(button, 0, button.getHeight())
        );
    }
}