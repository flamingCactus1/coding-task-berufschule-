package persistence.management;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import persistence.data.SavedState;
import utils.Config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Instant;

public class SaveManager {

    private static final Gson gson = new GsonBuilder()
            .registerTypeAdapter(Instant.class, new TypeAdapter<Instant>() {

                @Override
                public void write(JsonWriter jsonWriter, Instant instant) throws IOException {
                    jsonWriter.value(instant.toString());
                }

                @Override
                public Instant read(JsonReader jsonReader) throws IOException {
                    return Instant.parse(jsonReader.nextString());
                }
            }
                    .nullSafe())
            .setPrettyPrinting()
            .create();

    public static SavedState load() {
        if (!Files.isRegularFile(Config.SAVE_PATH)) {
            return null;
        }

        try {
            SavedState savedState = gson.fromJson(Files.readString(Config.SAVE_PATH), SavedState.class);
            if (savedState == null || savedState.getLasSeen() == null) {
                return null;
            }
            return savedState;
        } catch (IOException | RuntimeException exception) {
            System.err.println("Save file unreadable, starting fresh: "
                    + exception.getMessage());
            return null;
        }
    }

    public static void save(SavedState savedState) throws IOException {
        Path parent = Config.SAVE_PATH.getParent();
        Files.createDirectories(parent);

            Path temp = parent.resolve(Config.SAVE_PATH.getFileName() + ".tmp");
            Files.writeString(temp, gson.toJson(savedState));
            Files.move(temp, Config.SAVE_PATH,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);
    }
}
