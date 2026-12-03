package persistence.management;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.data.AnimalType;
import persistence.data.Need;
import persistence.data.SavedState;
import utils.Config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.EnumMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class SaveManagerTest {

    private static final Instant LAST_SEEN = Instant.parse("2026-01-15T10:30:00Z");
    private static final Instant LAST_TICK = Instant.parse("2026-01-15T10:29:45.123456789Z");

    private Path backup;

    @BeforeEach
    void backUpExistingSave() throws IOException {
        if (Files.exists(Config.SAVE_PATH)) {
            backup = Files.createTempFile("save-backup", ".json");
            Files.move(Config.SAVE_PATH, backup, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        }
    }

    @AfterEach
    void restoreSave() throws IOException {
        Files.deleteIfExists(Config.SAVE_PATH);
        Files.deleteIfExists(tempFile());
        if (backup != null) {
            Files.move(backup, Config.SAVE_PATH);
            backup = null;
        }
    }

    // ---------- helpers ----------

    private static Path tempFile() {
        return Config.SAVE_PATH.getParent().resolve(Config.SAVE_PATH.getFileName() + ".tmp");
    }

    private static void writeRaw(String content) throws IOException {
        Files.createDirectories(Config.SAVE_PATH.getParent());
        Files.writeString(Config.SAVE_PATH, content);
    }

    private static SavedState sampleState() {
        Map<Need, Integer> needs = new EnumMap<>(Need.class);
        needs.put(Need.HEALTH, 90);
        needs.put(Need.HUNGER, 40);
        needs.put(Need.THIRST, 55);
        needs.put(Need.WALK, 10);
        return SavedState.builder()
                .animalType(AnimalType.HORSE)
                .needs(needs)
                .needsMedicine(true)
                .isSleeping(true)
                .lasSeen(LAST_SEEN)
                .lastTick(LAST_TICK)
                .build();
    }

    // ---------- load ----------

    @Test
    void load_returnsNull_whenFileDoesNotExist() {
        assertNull(SaveManager.load());
    }

    @Test
    void load_returnsNull_whenPathIsDirectory() throws IOException {
        Files.createDirectories(Config.SAVE_PATH);
        try {
            assertNull(SaveManager.load());
        } finally {
            Files.deleteIfExists(Config.SAVE_PATH);
        }
    }

    @Test
    void load_returnsNull_whenFileIsEmpty() throws IOException {
        writeRaw("");
        assertNull(SaveManager.load());
    }

    @Test
    void load_returnsNull_whenJsonIsMalformed() throws IOException {
        writeRaw("{ this is not json");
        assertNull(SaveManager.load());
    }

    @Test
    void load_returnsNull_whenJsonIsWrongShape() throws IOException {
        writeRaw("[1, 2, 3]");
        assertNull(SaveManager.load());
    }

    @Test
    void load_returnsNull_whenLastSeenMissing() throws IOException {
        writeRaw("{\"animalType\":\"CAT\",\"needs\":{\"HEALTH\":50}}");
        assertNull(SaveManager.load());
    }

    @Test
    void load_returnsNull_whenLastSeenIsNull() throws IOException {
        writeRaw("{\"animalType\":\"CAT\",\"lasSeen\":null}");
        assertNull(SaveManager.load());
    }

    @Test
    void load_returnsNull_whenInstantIsInvalid() throws IOException {
        writeRaw("{\"animalType\":\"CAT\",\"lasSeen\":\"yesterday-ish\"}");
        assertNull(SaveManager.load());
    }

    @Test
    void load_returnsNull_whenNeedValueIsNotANumber() throws IOException {
        writeRaw("{\"lasSeen\":\"2026-01-15T10:30:00Z\",\"needs\":{\"HEALTH\":\"lots\"}}");
        assertNull(SaveManager.load());
    }

    @Test
    void load_acceptsMinimalValidFile() throws IOException {
        writeRaw("{\"lasSeen\":\"2026-01-15T10:30:00Z\"}");

        SavedState loaded = SaveManager.load();

        assertNotNull(loaded);
        assertEquals(LAST_SEEN, loaded.getLasSeen());
        assertNull(loaded.getAnimalType());
        assertNull(loaded.getNeeds());
        assertNull(loaded.getLastTick());
    }

    @Test
    void load_ignoresUnknownFields() throws IOException {
        writeRaw("{\"lasSeen\":\"2026-01-15T10:30:00Z\",\"somethingNew\":123}");

        SavedState loaded = SaveManager.load();

        assertNotNull(loaded);
        assertEquals(LAST_SEEN, loaded.getLasSeen());
    }

    // ---------- save ----------

    @Test
    void save_createsParentDirectoriesAndFile() throws IOException {
        SaveManager.save(sampleState());

        assertTrue(Files.isRegularFile(Config.SAVE_PATH));
    }

    @Test
    void save_writesReadableJson() throws IOException {
        SaveManager.save(sampleState());

        String json = Files.readString(Config.SAVE_PATH);
        assertTrue(json.contains("\"animalType\": \"HORSE\""), json);
        assertTrue(json.contains("\"lasSeen\": \"2026-01-15T10:30:00Z\""), json);
        assertTrue(json.contains("\n"), "expected pretty-printed output");
    }

    @Test
    void save_leavesNoTempFileBehind() throws IOException {
        SaveManager.save(sampleState());

        assertFalse(Files.exists(tempFile()));
    }

    @Test
    void save_overwritesExistingSave() throws IOException {
        SaveManager.save(sampleState());

        SavedState second = SavedState.builder()
                .animalType(AnimalType.OWL)
                .needs(Map.of(Need.HEALTH, 1))
                .lasSeen(Instant.parse("2027-02-02T02:02:02Z"))
                .build();
        SaveManager.save(second);

        SavedState loaded = SaveManager.load();
        assertNotNull(loaded);
        assertEquals(AnimalType.OWL, loaded.getAnimalType());
        assertEquals(Map.of(Need.HEALTH, 1), loaded.getNeeds());
        assertEquals(Instant.parse("2027-02-02T02:02:02Z"), loaded.getLasSeen());
    }

    @Test
    void save_replacesStaleTempFile() throws IOException {
        Files.createDirectories(Config.SAVE_PATH.getParent());
        Files.writeString(tempFile(), "stale garbage from a crashed save");

        SaveManager.save(sampleState());

        assertNotNull(SaveManager.load());
        assertFalse(Files.exists(tempFile()));
    }

    // ---------- round trip ----------

    @Test
    void roundTrip_preservesAllFields() throws IOException {
        SavedState original = sampleState();

        SaveManager.save(original);
        SavedState loaded = SaveManager.load();

        assertNotNull(loaded);
        assertEquals(original.getAnimalType(), loaded.getAnimalType());
        assertEquals(original.getNeeds(), loaded.getNeeds());
        assertEquals(original.isNeedsMedicine(), loaded.isNeedsMedicine());
        assertEquals(original.isSleeping(), loaded.isSleeping());
        assertEquals(original.getLasSeen(), loaded.getLasSeen());
        assertEquals(original.getLastTick(), loaded.getLastTick());
    }

    @Test
    void roundTrip_preservesNanosecondPrecision() throws IOException {
        SaveManager.save(sampleState());

        SavedState loaded = SaveManager.load();

        assertNotNull(loaded);
        assertEquals(LAST_TICK, loaded.getLastTick());
    }

    @Test
    void roundTrip_preservesEveryAnimalType() throws IOException {
        for (AnimalType type : AnimalType.values()) {
            SaveManager.save(SavedState.builder()
                    .animalType(type)
                    .lasSeen(LAST_SEEN)
                    .build());

            SavedState loaded = SaveManager.load();

            assertNotNull(loaded, "failed to load " + type);
            assertEquals(type, loaded.getAnimalType());
        }
    }

    @Test
    void roundTrip_handlesNullOptionalFields() throws IOException {
        SaveManager.save(SavedState.builder().lasSeen(LAST_SEEN).build());

        SavedState loaded = SaveManager.load();

        assertNotNull(loaded);
        assertNull(loaded.getAnimalType());
        assertNull(loaded.getNeeds());
        assertNull(loaded.getLastTick());
        assertFalse(loaded.isNeedsMedicine());
        assertFalse(loaded.isSleeping());
    }

    @Test
    void roundTrip_handlesEmptyNeedsMap() throws IOException {
        SaveManager.save(SavedState.builder()
                .needs(new EnumMap<>(Need.class))
                .lasSeen(LAST_SEEN)
                .build());

        SavedState loaded = SaveManager.load();

        assertNotNull(loaded);
        assertNotNull(loaded.getNeeds());
        assertTrue(loaded.getNeeds().isEmpty());
    }

    @Test
    void roundTrip_booleanFlagsAreIndependent() throws IOException {
        SaveManager.save(SavedState.builder()
                .needsMedicine(true)
                .isSleeping(false)
                .lasSeen(LAST_SEEN)
                .build());

        SavedState loaded = SaveManager.load();

        assertNotNull(loaded);
        assertTrue(loaded.isNeedsMedicine());
        assertFalse(loaded.isSleeping());
    }
}