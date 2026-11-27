import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class App9Test {

    @TempDir
    Path tempDir;

    @Test
    public void testCopyFileAndNotFoundThrows() throws IOException {
        Path src = tempDir.resolve("src.txt");
        Path dst = tempDir.resolve("dst.txt");
        Files.writeString(src, "Тест UTF-8", StandardCharsets.UTF_8);

        FileProcessorService.copyFile(src, dst);
        assertTrue(Files.exists(dst));
        assertEquals("Тест UTF-8", Files.readString(dst, StandardCharsets.UTF_8));

        assertThrows(IOException.class, () -> FileProcessorService.copyFile(tempDir.resolve("missing.txt"), dst));
    }

    @Test
    public void testCalculateStats() throws IOException {
        Path file = tempDir.resolve("stats.txt");
        Files.write(file, List.of("Привет мир", "Java NIO 9"), StandardCharsets.UTF_8);

        FileProcessorService.FileStats stats = FileProcessorService.calculateStats(file);
        assertEquals(2, stats.lines());
        assertEquals(5, stats.words());
        assertEquals(20, stats.chars());
    }

    @Test
    public void testFilterReviewsByRating() throws IOException {
        Path input = tempDir.resolve("reviews.txt");
        Path output = tempDir.resolve("output.txt");
        Files.write(input, List.of(
                "Отзыв 1;Супер;5",
                "Отзыв 2;Норм;3",
                "Отзыв 3;Хорошо;4",
                "Битая строка"), StandardCharsets.UTF_8);

        int count = FileProcessorService.filterReviewsByRating(input, output, 4);
        assertEquals(2, count);
        List<String> result = Files.readAllLines(output, StandardCharsets.UTF_8);
        assertEquals(2, result.size());
    }

    @Test
    public void testListAndWalkTxtFiles() throws IOException {
        Files.writeString(tempDir.resolve("a.txt"), "1", StandardCharsets.UTF_8);
        Files.writeString(tempDir.resolve("b.csv"), "2", StandardCharsets.UTF_8);
        Path sub = tempDir.resolve("sub");
        Files.createDirectories(sub);
        Files.writeString(sub.resolve("c.txt"), "3", StandardCharsets.UTF_8);

        assertEquals(1, FileProcessorService.listFilesByExtension(tempDir, ".txt").size());
        assertEquals(2, FileProcessorService.walkFilesByExtension(tempDir, ".txt").size());
    }
}
