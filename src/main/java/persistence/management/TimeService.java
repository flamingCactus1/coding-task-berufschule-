package persistence.management;

import model.Pet;

import java.time.Duration;
import java.time.Instant;

/**
 * The only place with time logic. The Swing timer just calls catchUp(Instant.now()).
 * lastTick lives here, not in Pet.
 */
public class TimeService {

    private final Pet pet;
    private final long tickMinutes;
    private final long maxTicks;
    private Instant lastTick; // null = fresh start / old save without lastTick

    public TimeService(Pet pet, Instant lastTick, long tickMinutes, long maxTicks) {
        if (tickMinutes <= 0) throw new IllegalArgumentException("tickMinutes must be > 0");
        this.pet = pet;
        this.lastTick = lastTick;
        this.tickMinutes = tickMinutes;
        this.maxTicks = maxTicks;
    }

    /** Needed when saving (SavedState.lastTick). */
    public Instant getLastTick() {
        return lastTick;
    }

    /** @return number of ticks that were applied */
    public long catchUp(Instant now) {
        if (lastTick == null) {
            lastTick = now;
            return 0;
        }

        // Sleeping pet: nothing is calculated. Move lastTick forward, otherwise
        // the whole sleep time would be charged the moment the pet wakes up.
        if (pet.isSleeping()) {
            lastTick = now;
            return 0;
        }

        Duration elapsed = Duration.between(lastTick, now);

        // System clock set back: 0 ticks, re-anchor
        if (elapsed.isNegative()) {
            lastTick = now;
            return 0;
        }

        long ticks = elapsed.toMinutes() / tickMinutes;
        if (ticks == 0) {
            return 0;
        }

        if (ticks > maxTicks) {
            // Very long pause: cap and drop the rest
            ticks = maxTicks;
            applyTicks(ticks);
            lastTick = now;
            return ticks;
        }

        applyTicks(ticks);
        // NOT "now": keeps the remainder (e.g. 30 of 90 minutes)
        lastTick = lastTick.plus(Duration.ofMinutes(ticks * tickMinutes));
        return ticks;
    }

    private void applyTicks(long ticks) {
        for (long i = 0; i < ticks; i++) {
            pet.decreaseNeeds();
        }
    }
}