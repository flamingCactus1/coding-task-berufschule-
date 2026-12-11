package controller;

import model.Pet;
import model.PetListener;
import persistence.management.TimeService;
import ui.BarPanel;
import ui.ButtonPanel;
import view.GamePanel;

import javax.swing.*;
import java.time.Instant;

public class GameController {

    private final Pet pet;
    private final TimeService timeService;
    private final GamePanel view;
    private final Timer timer;

    public GameController(Pet pet,
                          TimeService timeService,
                          GamePanel view) {

        this.pet = pet;
        this.timeService = timeService;
        this.view = view;

        register(view.getPetView());

        for (BarPanel bar : view.getBars()) {
            register(bar);
        }

        register(view.getButtonPanel());

        ButtonPanel buttons = view.getButtonPanel();

        buttons.getEatButton().addActionListener(e ->
                care(pet::feed, "food", "Essen"));

        buttons.getDrinkButton().addActionListener(e ->
                care(pet::giveDrink, "drink", "Trinken"));

        buttons.getWalkButton().addActionListener(e ->
                care(pet::goOutside, "outdoor", "Rausgehen"));

        buttons.getPetButton().addActionListener(e ->
                care(pet::pet, "heart", "Streicheln"));

        buttons.getMedicineButton().addActionListener(e -> {
            if (pet.needsMedicine()) {
                care(pet::giveMedicine, "medicine", "Medizin");
            }
        });

        buttons.getSleepButton().addActionListener(e -> {
            timeService.catchUp(Instant.now());

            pet.setSleeping(!pet.isSleeping());

            view.getItemOverlay().showFeedback(
                    pet.isSleeping()
                            ? "Tiefschlaf"
                            : "Aufgewacht"
            );
        });

        timer = new Timer(1000, e ->
                timeService.catchUp(Instant.now()));
    }

    private void register(PetListener listener) {
        pet.addListener(listener);
        listener.onPetChanged(pet);
    }

    private void care(Runnable action,
                      String sprite,
                      String label) {

        if (pet.isSleeping()) return;

        action.run();
        view.getItemOverlay().show(sprite, label);
    }

    public void start() {
        timeService.catchUp(Instant.now());
        timer.start();
    }

    public void stop() {
        timer.stop();
    }
}