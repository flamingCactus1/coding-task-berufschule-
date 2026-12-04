package utils;

import java.nio.file.Path;

public final class Config {

    public static final int TICK_MINUTES = 60;
    public static final int TICK_INTERVAL_MS = 60_000;
    public static final int TICK_INTERVAL_MS_FOR_TESTING = 1000;
    public static final String SAVE_FOLDER = "src/main/java/utils/";
    public static final String SAVE_FILE = "tamagotchi.json";
    public static final Path SAVE_PATH = Path.of(SAVE_FOLDER, SAVE_FILE);

}
