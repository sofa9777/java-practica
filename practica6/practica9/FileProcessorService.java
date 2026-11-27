import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class FileProcessorService {

    public static void prepareDataDirectory(Path baseDir, Path reviewsFile) throws IOException {
        Files.createDirectories(baseDir); //записывает список строк в файл

        if (!Files.exists(reviewsFile)) {
            List<String> sampleReviews = List.of(
                    "Аня;Отличный сервис и быстрая доставка!;5",
                    "Иван;Товар пришёл с небольшой царапиной.;3",
                    "Елена;Всё понравилось, буду заказывать ещё.;4",
                    "Максим;Ужасная упаковка, коробка помята.;2",
                    "Ольга;Прекрасное качество, рекомендую!;5",
                    "Дмитрий;В целом нормально, но курьер опоздал.;3",
                    "Софья;Супер, всё работает идеально!;5",
                    "Артем;Не подошёл размер, оформил возврат.;1",
                    "Мария;Хороший магазин, вежливый персонал.;4",
                    "БИТАЯ_СТРОКА_БЕЗ_РЕЙТИНГА",
                    "Сергей;Некорректный рейтинг;ОЧЕНЬ_ПЛОХО");
            Files.write(reviewsFile, sampleReviews, StandardCharsets.UTF_8);
        }

        Path notesFile = baseDir.resolve("notes.txt");
        if (!Files.exists(notesFile)) {
            Files.writeString(notesFile, "Служебная заметка для проверки обхода .txt файлов", StandardCharsets.UTF_8);
        }
        Path subDir = baseDir.resolve("archive");
        Files.createDirectories(subDir);
        Path archivedTxt = subDir.resolve("old_reviews.txt");
        if (!Files.exists(archivedTxt)) {
            Files.writeString(archivedTxt, "Архивный отзыв;5", StandardCharsets.UTF_8);
        }
    }

    public static void copyFile(Path src, Path dst) throws IOException {
        if (!Files.exists(src)) {
            throw new IOException("Исходный файл для копирования не найден: " + src.toAbsolutePath());
        }
        if (dst.getParent() != null) {
            Files.createDirectories(dst.getParent());
        }
        Files.copy(src, dst, StandardCopyOption.REPLACE_EXISTING);
    }

    public static FileStats calculateStats(Path file) throws IOException { //статистика файла
        if (!Files.exists(file)) {
            throw new IOException("Файл для подсчёта статистики не найден: " + file);
        }
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        int lineCount = lines.size();
        int wordCount = 0;
        int charCount = 0;

        for (String line : lines) {
            charCount += line.length(); //считаем символы прибавлениеим длины каждой строчки к счетчику
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {

                String[] words = trimmed.split("[\\s;]+");
                wordCount += words.length;
            }
        }
        return new FileStats(lineCount, wordCount, charCount);
    }

    public static int filterReviewsByRating(Path inputFile, Path outputFile, int minRating) throws IOException {
        List<String> lines = Files.readAllLines(inputFile, StandardCharsets.UTF_8);
        List<String> filtered = new ArrayList<>();

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.trim().isEmpty())
                continue;

            String[] parts = line.split(";");
            if (parts.length < 3) {
                System.out.println("[Пропуск некорректной строки №" + (i + 1) + "]: " + line);
                continue;
            }

            try {
                int rating = Integer.parseInt(parts[parts.length - 1].trim());
                if (rating >= minRating) {
                    filtered.add(line);
                }
            } catch (NumberFormatException e) {
                System.out.println("[Пропуск строки с нечисловым рейтингом №" + (i + 1) + "]: " + line);
            }
        }

        Files.write(outputFile, filtered, StandardCharsets.UTF_8);
        return filtered.size();
    }

    public static List<Path> listFilesByExtension(Path dir, String extension) throws IOException {
        List<Path> result = new ArrayList<>();
        try (Stream<Path> stream = Files.list(dir)) { //нерекурсивно открывают поток путей
            List<Path> entries = stream.toList();
            for (Path p : entries) {
                if (Files.isRegularFile(p) && p.getFileName().toString().endsWith(extension)) {
                    result.add(p);
                }
            }
        }
        return result;
    }

    public static List<Path> walkFilesByExtension(Path dir, String extension) throws IOException {
        List<Path> result = new ArrayList<>();
        try (Stream<Path> stream = Files.walk(dir)) { //рекурсивно открывают поток путей
            List<Path> entries = stream.toList();
            for (Path p : entries) {
                if (Files.isRegularFile(p) && p.getFileName().toString().endsWith(extension)) {
                    result.add(p);
                }
            }
        }
        return result;
    }

    public record FileStats(int lines, int words, int chars) {
        @Override
        public String toString() {
            return String.format("Строк: %d | Слов: %d | Символов: %d", lines, words, chars);
        }
    }
}
