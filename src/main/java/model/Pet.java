package model;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class Pet {
    public static final int MAX_VALUE = 4;
    public static final int MIN_VALUE = 1;
    private static final int SICK_THRESHOLD = 1;   // Balken mit Wert <= 1 zählen als "fast leer"
    private static final int SICK_COUNT = 3;       // ab 3 solchen Balken: Medizin nötig
    private static final int MEDICINE_TARGET = 3; // Medizin fült auf 3 von 4

    private final Map<Need, Integer> values = new EnumMap<>(Need.class);
    private final List<PetListener> listeners = new CopyOnWriteArrayList<>();
    private PetType type = PetType.PET_1;
    private boolean sleeping = false;
    private boolean needsMedicine = false;

    // Constructor
    public Pet() {
        // setzt MAX_VALUE bei allen Needs im Enum
        for (int i = 0; i < Need.values().length; i++) {
            values.put(Need.values()[i], MAX_VALUE);
        }
    }

    // Getter
    public int getValue(Need need) { return values.get(need); }
    public PetType getType()       { return type; }
    public boolean isSleeping()    { return sleeping; }
    public boolean needsMedicine() { return needsMedicine; }

    public void setType(PetType type) {
        if (this.type == type) return;
        this.type = type;
        fireChanged();
    }

    public void setSleeping(boolean sleeping) {
        if (this.sleeping == sleeping) return;
        this.sleeping = sleeping;
        fireChanged();
    }

     // Hilfsmethode gibt true zurück wenn sich der Wert geädert hat und validiert den Bereich
    private boolean changeValue(Need need, int aenderung) {
        int oldValue = values.get(need);
        int newValue = oldValue + aenderung;

        if (newValue < MIN_VALUE) {
            newValue = MIN_VALUE;
        } else if (newValue > MAX_VALUE) {
            newValue = MAX_VALUE;
        }

        values.put(need, newValue);
        return oldValue != newValue;

    }

    public void addListener(PetListener listener) {
        listeners.add(listener);
    }
    public void removeListener(PetListener listener) {
        listeners.remove(listener);
    }

    // benachrichtigt alle registrierten Listener, indem es bei jedem einzelnen die Methode onPetChanged() aufruft.
    private void fireChanged() {
        for (PetListener l : listeners) {
            l.onPetChanged(this);
        }
    }

    // Hilfsmethode für die care-methoden. fireChange nur wenn Änderung.
    private void doCareAction(Need need) {
        if (sleeping) return;
        if (changeValue(need, +1)) {
            fireChanged();
        }
    }

    // care-methoden
    public void feed()      { doCareAction(Need.FOOD); }
    public void giveDrink() { doCareAction(Need.DRINK); }
    public void goOutside() { doCareAction(Need.OUTDOOR); }
    public void pet()       { doCareAction(Need.HEART); }

    // für die zeitgesteuerte Senkung der Balken
    public void decreaseNeeds() {
        for (Need need : Need.values()) {
            changeValue(need, -1);
        }
        if (!needsMedicine && countLowNeeds() >= SICK_COUNT) {
            needsMedicine = true;
        }
        fireChanged();
    }

    // Hilfsmethode für decreaseNeeds
    private int countLowNeeds() {
        int count = 0;
        for (Need need : Need.values()) {
            if (values.get(need) <= SICK_THRESHOLD) count++;
        }
        return count;
    }

    // setzt Werte zurück auf
    public void giveMedicine() {
        if (sleeping || !needsMedicine) return;
        for (Need need : Need.values()) {
            if (values.get(need) <= SICK_THRESHOLD) {
                values.put(need, MEDICINE_TARGET);
            }
        }
        needsMedicine = false;
        fireChanged();
    }

    // Zustand aus "Speicher" wiederherstellen
    public void restore(PetType petType, Map<Need, Integer> savedValues,
                        boolean needsMedicine, boolean sleeping) {
        this.type = petType;
        for (Need need : Need.values()) { // iteriert über alle Needs
            Integer savedValue = savedValues.get(need); // gespeicherten Wert des Bedürfnisses aus Map holen
            int value = (savedValue == null) ? MAX_VALUE : savedValue; // wenn kein Wert existiert dann Max_value setzen
            values.put(need, Math.max(MIN_VALUE, Math.min(MAX_VALUE, value))); // verhindert dass der Wert zu klein oder Groß wird und speichert Wert in Map
        }
        this.needsMedicine = needsMedicine; // werden einfach übernommen
        this.sleeping = sleeping;
        fireChanged();
    }
}
