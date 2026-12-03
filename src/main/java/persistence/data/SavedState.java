package persistence.data;

import lombok.Builder;
import lombok.Getter;
import model.Need;

import java.time.Instant;
import java.util.Map;

@Builder
@Getter
public class SavedState {
    private AnimalType animalType;
    private Map<Need, Integer> needs;
    boolean needsMedicine;
    boolean isSleeping;
    Instant lasSeen;
    Instant lastTick;

    private SavedState(AnimalType animalType, Map<Need, Integer> needs,
                      boolean needsMedicine, boolean isSleeping, Instant lasSeen, Instant lastTick) {
        this.animalType = animalType;
        this.needs = needs;
        this.needsMedicine = needsMedicine;
        this.isSleeping = isSleeping;
        this.lasSeen = lasSeen;
        this.lastTick = lastTick;
    }
}
