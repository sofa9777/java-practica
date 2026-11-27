import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;

public class LogService {
    private static final Path LOG_PATH = Path.of("log.txt");

    public static void logMessage(String message) {
        String logEntry = String.format("[%s] SUCCESS: %s%n", LocalDateTime.now(), message);
        try {
            Files.writeString(
                    LOG_PATH,
                    logEntry,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Не удалось записать лог в файл: " + e.getMessage());
        }
    }
}
