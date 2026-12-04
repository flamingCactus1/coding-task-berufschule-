package persistence.data;

import lombok.Builder;
import lombok.Getter;
import model.Need;
import model.PetType;

import java.time.Instant;
import java.util.Map;


@Builder
@Getter
public class SavedState {
    private PetType petType;
    private Map<Need, Integer> needs;
    boolean needsMedicine;
    boolean isSleeping;
    Instant lasSeen;
    Instant lastTick;

    private SavedState(PetType petType, Map<Need, Integer> needs,
                       boolean needsMedicine, boolean isSleeping, Instant lasSeen, Instant lastTick) {
        this.petType = petType;
        this.needs = needs;
        this.needsMedicine = needsMedicine;
        this.isSleeping = isSleeping;
        this.lasSeen = lasSeen;
        this.lastTick = lastTick;
    }
}
