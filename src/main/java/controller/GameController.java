package controller;

import model.ItemType;
import model.Pet;
import model.PetListener;
import model.PetType;
import persistence.management.TimeService;
import ui.BarPanel;
import ui.ButtonPanel;
import utils.ItemCatalog;
import view.GamePanel;

import javax.swing.*;
import java.time.Instant;

public class GameController {

    private final Pet pet;
    private final TimeService timeService;
    private final GamePanel view;
    private final Timer timer;
    private Runnable onTicksApplied = () -> {};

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

        view.getAnimalButton().addActionListener(e -> {
            PetType[] types = PetType.values();
            PetType next = types[(pet.getType().ordinal() + 1) % types.length];
            pet.setType(next);
        });

        buttons.getEatButton().addActionListener(e ->
                care(pet::feed, ItemCatalog.random(ItemType.FOOD)));

        buttons.getDrinkButton().addActionListener(e ->
                care(pet::giveDrink, ItemCatalog.random(ItemType.DRINK)));

        buttons.getWalkButton().addActionListener(e ->
                care(pet::goOutside, "draussen_icon", "Rausgehen"));

        buttons.getPetButton().addActionListener(e ->
                care(pet::pet, "gesundheit_icon", "Streicheln"));

        buttons.getMedicineButton().addActionListener(e -> {
            if (pet.needsMedicine()) {
                care(pet::giveMedicine, ItemCatalog.random(ItemType.MEDICINE));
            }
        });

        buttons.getSleepButton().addActionListener(e -> {
            tick();

            pet.setSleeping(!pet.isSleeping());

            view.getItemOverlay().showFeedback(
                    pet.isSleeping()
                            ? "Tiefschlaf"
                            : "Aufgewacht"
            );
        });

        timer = new Timer(1000, e -> tick());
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

    private void care(Runnable action,
                      String sprite) {

        if (pet.isSleeping()) return;

        action.run();
        view.getItemOverlay().show(sprite);
    }

    public void setOnTicksApplied(Runnable onTicksApplied) {
        this.onTicksApplied = onTicksApplied;
    }

    private void tick() {
        long ticks = timeService.catchUp(Instant.now());
        if (ticks > 0) {
            onTicksApplied.run();
        }
    }

    public void start() {
        tick();
        timer.start();
    }

    public void stop() {
        timer.stop();
    }
}