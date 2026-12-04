package persistence.management;

import model.Need;
import model.Pet;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TimeServiceTest {
    private static final Instant NOW = Instant.parse("2026-12-03T12:00:00Z");
    private final Clock clock = Clock.fixed(NOW, ZoneOffset.UTC);

    @Test
    void threeHoursLowersNeedsByThree() {
        Pet pet = new Pet();
        TimeService ts = new TimeService(pet, clock, NOW.minus(Duration.ofHours(3)));

        assertEquals(3, ts.catchUp());
        assertEquals(Pet.MAX_VALUE - 3, pet.getValue(Need.FOOD));   // 4 - 3 = 1
        assertEquals(NOW, ts.getLastTick());
    }

    @Test
    void ninetyMinutesLowersByOneAndKeepsRemainder() {
        Instant start = NOW.minus(Duration.ofMinutes(90));
        Pet pet = new Pet();
        TimeService ts = new TimeService(pet, clock, start);

        assertEquals(1, ts.catchUp());
        assertEquals(Pet.MAX_VALUE - 1, pet.getValue(Need.FOOD));
        assertEquals(start.plus(Duration.ofMinutes(60)), ts.getLastTick());
    }
}
