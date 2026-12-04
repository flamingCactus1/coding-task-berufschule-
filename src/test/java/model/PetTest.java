package model;

import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class PetTest {

    // ---------- Grundzustand ----------

    @Test
    void newPetHasFullValues() {
        Pet pet = new Pet();
        for (Need n : Need.values()) assertEquals(Pet.MAX_VALUE, pet.getValue(n));
    }

    @Test
    void newPetIsHealthyAndAwake() {
        Pet pet = new Pet();
        assertFalse(pet.needsMedicine());
        assertFalse(pet.isSleeping());
    }

    // ---------- decreaseNeeds ----------

    @Test
    void decreaseLowersAllValuesByOne() {
        Pet pet = new Pet();
        pet.decreaseNeeds();
        for (Need n : Need.values()) assertEquals(Pet.MAX_VALUE - 1, pet.getValue(n));
    }

    @Test
    void decreaseNeverGoesBelowMin() {
        Pet pet = new Pet();
        for (int i = 0; i < 20; i++) pet.decreaseNeeds();
        for (Need n : Need.values()) assertEquals(Pet.MIN_VALUE, pet.getValue(n));
    }

    // ---------- Aktionen ----------

    @Test
    void feedIncreasesOnlyFood() {
        Pet pet = new Pet();
        pet.decreaseNeeds();
        pet.feed();
        assertEquals(Pet.MAX_VALUE, pet.getValue(Need.FOOD));
        assertEquals(Pet.MAX_VALUE - 1, pet.getValue(Need.DRINK));
    }

    @Test
    void eachActionIncreasesItsOwnNeed() {
        Pet pet = new Pet();
        pet.decreaseNeeds();
        pet.decreaseNeeds();                      // alle auf MAX-2
        pet.feed();
        pet.giveDrink();
        pet.goOutside();
        pet.pet();
        for (Need n : Need.values()) assertEquals(Pet.MAX_VALUE - 1, pet.getValue(n));
    }

    @Test
    void feedAtMaxDoesNothing() {
        Pet pet = new Pet();
        pet.feed();
        assertEquals(Pet.MAX_VALUE, pet.getValue(Need.FOOD));
    }

    // ---------- Medizinregel ----------

    @Test
    void medicineNeededAfterThreeDecreases() {
        Pet pet = new Pet();
        for (int i = 0; i < 2; i++) pet.decreaseNeeds();
        assertFalse(pet.needsMedicine());
        pet.decreaseNeeds();
        assertTrue(pet.needsMedicine());
    }

    @Test
    void feedingDoesNotRemoveSickness() {
        Pet pet = new Pet();
        for (int i = 0; i < 3; i++) pet.decreaseNeeds();
        pet.feed();
        assertTrue(pet.needsMedicine());
    }

    @Test
    void medicineHealsAndRaisesLowValues() {
        Pet pet = new Pet();
        for (int i = 0; i < 3; i++) pet.decreaseNeeds();
        pet.giveMedicine();
        assertFalse(pet.needsMedicine());
        for (Need n : Need.values()) assertEquals(3, pet.getValue(n));
    }

    @Test
    void medicineKeepsValuesAboveThreshold() {
        Pet pet = new Pet();
        for (int i = 0; i < 3; i++) pet.decreaseNeeds();   // alle auf 1
        pet.feed();                                        // FOOD = 2
        pet.giveMedicine();
        assertEquals(2, pet.getValue(Need.FOOD));          // blieb unverändert
        assertEquals(3, pet.getValue(Need.DRINK));         // angehoben
    }

    @Test
    void medicineWithoutSicknessDoesNothing() {
        Pet pet = new Pet();
        pet.decreaseNeeds();
        pet.giveMedicine();
        assertEquals(Pet.MAX_VALUE - 1, pet.getValue(Need.FOOD));
    }

    // ---------- Schlaf ----------

    @Test
    void sleepingBlocksActions() {
        Pet pet = new Pet();
        pet.decreaseNeeds();
        pet.setSleeping(true);
        pet.feed();
        assertEquals(Pet.MAX_VALUE - 1, pet.getValue(Need.FOOD));
    }

    @Test
    void sleepingBlocksMedicine() {
        Pet pet = new Pet();
        for (int i = 0; i < 3; i++) pet.decreaseNeeds();
        pet.setSleeping(true);
        pet.giveMedicine();
        assertTrue(pet.needsMedicine());
    }

    @Test
    void wakingUpAllowsActionsAgain() {
        Pet pet = new Pet();
        pet.decreaseNeeds();
        pet.setSleeping(true);
        pet.setSleeping(false);
        pet.feed();
        assertEquals(Pet.MAX_VALUE, pet.getValue(Need.FOOD));
    }

    // ---------- Listener ----------

    @Test
    void listenerIsCalledOncePerAction() {
        Pet pet = new Pet();
        pet.decreaseNeeds();
        int[] counter = {0};
        pet.addListener(p -> counter[0]++);
        pet.feed();
        pet.giveDrink();
        pet.goOutside();
        pet.pet();
        assertEquals(4, counter[0]);
    }

    @Test
    void listenerIsCalledOncePerDecrease() {
        Pet pet = new Pet();
        int[] counter = {0};
        pet.addListener(p -> counter[0]++);
        pet.decreaseNeeds();
        assertEquals(1, counter[0]);
    }

    @Test
    void listenerNotCalledWhenNothingChanges() {
        Pet pet = new Pet();
        int[] counter = {0};
        pet.addListener(p -> counter[0]++);
        pet.feed();
        assertEquals(0, counter[0]);
    }

    @Test
    void listenerCalledOnTypeAndSleepChange() {
        Pet pet = new Pet();
        int[] counter = {0};
        pet.addListener(p -> counter[0]++);
        pet.setType(PetType.OWL);
        pet.setSleeping(true);
        assertEquals(2, counter[0]);
    }

    @Test
    void removedListenerIsNotCalled() {
        Pet pet = new Pet();
        int[] counter = {0};
        PetListener l = p -> counter[0]++;
        pet.addListener(l);
        pet.removeListener(l);
        pet.decreaseNeeds();
        assertEquals(0, counter[0]);
    }

    // ---------- Tierwechsel ----------

    @Test
    void changingTypeKeepsValues() {
        Pet pet = new Pet();
        pet.decreaseNeeds();
        pet.setType(PetType.OWL);
        assertEquals(PetType.OWL, pet.getType());
        assertEquals(Pet.MAX_VALUE - 1, pet.getValue(Need.FOOD));
    }

    // ---------- restore ----------

    @Test
    void restoreClampsInvalidValues() {
        Pet pet = new Pet();
        Map<Need, Integer> m = new EnumMap<>(Need.class);
        m.put(Need.FOOD, 99);
        m.put(Need.DRINK, -4);
        pet.restore(PetType.HORSE, m, false, false);
        assertEquals(Pet.MAX_VALUE, pet.getValue(Need.FOOD));
        assertEquals(Pet.MIN_VALUE, pet.getValue(Need.DRINK));
        assertEquals(Pet.MAX_VALUE, pet.getValue(Need.OUTDOOR));   // fehlte -> Startwert
        assertEquals(PetType.HORSE, pet.getType());
    }

    @Test
    void restoreSetsFlags() {
        Pet pet = new Pet();
        pet.restore(PetType.CAT, new EnumMap<>(Need.class), true, true);
        assertTrue(pet.needsMedicine());
        assertTrue(pet.isSleeping());
    }
}
