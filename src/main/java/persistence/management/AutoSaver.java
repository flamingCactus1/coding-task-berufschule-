package persistence.management;

import service.TimeService;
import model.Need;
import model.Pet;
import model.PetListener;
import persistence.data.SavedState;

import java.io.IOException;
import java.time.Instant;
import java.util.EnumMap;
import java.util.Map;

public class AutoSaver implements PetListener {
    private final Pet pet;
    private final TimeService timeService;

    public AutoSaver(Pet pet, TimeService timeService) {
        this.pet = pet;
        this.timeService = timeService;
    }

    @Override
    public void onPetChanged(Pet changed) {
        saveNow();
    }

    public void saveNow() {
        Map<Need, Integer> needs = new EnumMap<>(Need.class);
        for (Need need : Need.values()) {
            needs.put(need, pet.getValue(need));
        }

        SavedState state = SavedState.builder()
                .petType(pet.getType())
                .needs(needs)
                .needsMedicine(pet.needsMedicine())
                .isSleeping(pet.isSleeping())
                .lasSeen(Instant.now())            // SaveManager.load() rejects saves without it
                .lastTick(timeService.getLastTick())
                .build();

        try {
            SaveManager.save(state);
        } catch (IOException e) {
            System.err.println("Could not save game: " + e.getMessage());
        }
    }
}
