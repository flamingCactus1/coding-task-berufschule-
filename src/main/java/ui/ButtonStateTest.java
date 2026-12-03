package ui;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;

public class ButtonStateTest {
    public static void main(String[] args) {
        JFrame frame = new JFrame("State Buttons Test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ButtonPanel buttonPanel = new ButtonPanel();

        JPanel controlPanel = new JPanel();
        JCheckBox sleepBox = new JCheckBox("Schlafen (Sleeping)");
        JCheckBox medBox = new JCheckBox("Braucht Medizin (Needs Medicine)");


        ActionListener stateUpdater = e -> {
            buttonPanel.updateState(sleepBox.isSelected(), medBox.isSelected());
        };
        sleepBox.addActionListener(stateUpdater);
        medBox.addActionListener(stateUpdater);

        JButton sleepButton = buttonPanel.getSleepButton();


        for (ActionListener al : sleepButton.getActionListeners()) {
            sleepButton.removeActionListener(al);
        }


        sleepButton.addActionListener(e -> {

            if (sleepBox.isSelected()) {
                sleepBox.setSelected(false);
            } else {
                sleepBox.setSelected(true);
            }

            buttonPanel.updateState(sleepBox.isSelected(), medBox.isSelected());
        });


        controlPanel.add(sleepBox);
        controlPanel.add(medBox);

        frame.getContentPane().add(controlPanel, BorderLayout.NORTH);
        frame.getContentPane().add(buttonPanel, BorderLayout.CENTER);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}