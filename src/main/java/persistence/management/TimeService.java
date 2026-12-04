package persistence.management;

import lombok.Getter;
import model.Pet;
import utils.Config;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.stream.IntStream;

@Getter
public class TimeService {

    public static final int MAX_TICKS = 4;

    private final Pet pet;
    private final Clock clock;
    private Instant lastTick;

    public TimeService(Pet pet, Clock clock, Instant lastTick) {
        this.pet = pet;
        this.clock = clock;
        this.lastTick = lastTick;
    }

    public int catchUp() {
        Instant now = clock.instant();

        if (pet.isSleeping()) {
            lastTick = now;
            return 0;
        }

        Duration elapsed = Duration.between(lastTick, now);

        if (elapsed.isNegative()) {
            lastTick = now;
            return 0;
        }

        long rawTicks = elapsed.toMinutes() / Config.TICK_MINUTES;
        int ticks = (int) Math.min(rawTicks, MAX_TICKS);

        IntStream.range(0, ticks).forEach(i -> pet.decreaseNeeds());

        if (rawTicks > MAX_TICKS) {
            lastTick = now;
        } else {
            lastTick = lastTick.plus(Duration.ofMinutes((long) ticks * Config.TICK_MINUTES));
        }
        return ticks;
    }


}
