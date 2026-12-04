package persistence.management;

import model.Need;
import model.Pet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static utils.Config.TICK_MINUTES;
import static utils.Config.TICK_INTERVAL_MS_FOR_TESTING;

class TimeServiceTest {

    private static final long MAX_TICKS = 4;

    private final Instant now = Instant.parse("2026-12-04T12:00:00Z");
    private Pet pet;

    @BeforeEach
    void setUp() {
        pet = new Pet(); // all needs start at MAX_VALUE = 4
    }

    private TimeService serviceWithLastTick(Instant lastTick, long maxTicks) {
        return new TimeService(pet, lastTick, TICK_MINUTES, maxTicks);
    }

    private void assertAllNeeds(int expected) {
        for (Need need : Need.values()) {
            assertEquals(expected, pet.getValue(need), need.name());
        }
    }

    @Test
    void threeHoursBack_decreasesThreeTimes() {
        TimeService service = serviceWithLastTick(now.minus(Duration.ofHours(3)), MAX_TICKS);

        assertEquals(3, service.catchUp(now));
        assertAllNeeds(1);                       // 4 - 3
        assertEquals(now, service.getLastTick());
    }

    @Test
    void ninetyMinutes_oneTickAndKeepsRemainder() {
        Instant last = now.minus(Duration.ofMinutes(90));
        TimeService service = serviceWithLastTick(last, MAX_TICKS);

        assertEquals(1, service.catchUp(now));
        assertAllNeeds(3);                       // 4 - 1
        assertEquals(last.plus(Duration.ofMinutes(60)), service.getLastTick());
    }

    @Test
    void sleepingPet_noTicks() {
        pet.setSleeping(true);
        TimeService service = serviceWithLastTick(now.minus(Duration.ofHours(5)), MAX_TICKS);

        assertEquals(0, service.catchUp(now));
        assertAllNeeds(4);
        assertEquals(now, service.getLastTick());
    }

    @Test
    void longPause_isCapped() {
        TimeService service = serviceWithLastTick(now.minus(Duration.ofDays(365)), 2);

        assertEquals(2, service.catchUp(now));
        assertAllNeeds(2);                       // 4 - 2
        assertEquals(now, service.getLastTick());
    }

    @Test
    void clockSetBack_noTicks() {
        TimeService service = serviceWithLastTick(now.plus(Duration.ofHours(2)), MAX_TICKS);

        assertEquals(0, service.catchUp(now));
        assertAllNeeds(4);
    }
}

/*
 * ---- Wiring (main window / app class) ----
 *
 * // Config: TICK_MINUTES = 1; CHECK_INTERVAL_MS = 1000 (testing) / 60_000 (production)
 *
 * SavedState s = SaveManager.load();
 * Instant lastTick = (s != null) ? s.getLastTick() : null;   // fallback: s.getLasSeen()
 * TimeService timeService = new TimeService(pet, lastTick, Config.TICK_MINUTES, 100);
 *
 * timeService.catchUp(Instant.now());   // once at startup, before showing the UI
 *
 * javax.swing.Timer timer = new javax.swing.Timer(Config.CHECK_INTERVAL_MS,
 *         e -> timeService.catchUp(Instant.now()));
 * timer.start();
 *
 * // when saving: .lastTick(timeService.getLastTick())
 */