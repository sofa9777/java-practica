import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class App9 {
    public static void main(String[] args) {
        System.out.println("=== Практическая работа №9. Работа с файлами (I/O, NIO) ===");
        System.out.println("Студент: Стрельникова С.Д. | Вариант: 16 (reviews.txt, рейтинг >= 4, .txt)\n");

        Path root = Files.exists(Paths.get("practica9")) ? Paths.get("practica9", "data", "v16")
                : Paths.get("data", "v16"); //опр путь к data/v16
        Path reviewsFile = root.resolve("reviews.txt");
        Path backupFile = root.resolve("reviews_backup.txt");
        Path outputFile = root.resolve("output.txt");

        try {

            FileProcessorService.prepareDataDirectory(root, reviewsFile);
            System.out.println("Рабочий каталог: " + root.toAbsolutePath() + "\n");

            System.out.println("--- 1. Копирование файла copy(src, dst) ---");
            FileProcessorService.copyFile(reviewsFile, backupFile);
            System.out.println(
                    "Успешно скопирован файл: " + reviewsFile.getFileName() + " -> " + backupFile.getFileName());

            try {
                FileProcessorService.copyFile(root.resolve("non_existent.txt"), backupFile);
            } catch (IOException e) {
                System.out.println("[Ожидаемая проверка существования]: " + e.getMessage());
            }
            System.out.println();

            System.out.println("--- 2. Статистика входного файла reviews.txt ---");
            FileProcessorService.FileStats stats = FileProcessorService.calculateStats(reviewsFile); //печатаем в консоль статистику
            System.out.println(stats + "\n");
 //считаем колво строк слов и символов в коробку стартс
            System.out.println("--- 3. Фильтрация отзывов (рейтинг >= 4) -> output.txt ---");
            int savedCount = FileProcessorService.filterReviewsByRating(reviewsFile, outputFile, 4);
            System.out.println("Отобрано и записано в output.txt строк: " + savedCount);
            System.out.println("Содержимое output.txt:");
            List<String> outLines = Files.readAllLines(outputFile, StandardCharsets.UTF_8);
            for (String line : outLines) {
                System.out.println("  " + line);
            }
            System.out.println();

            System.out.println("--- 4. Обход каталога data/v16 (расширение .txt) ---");
            List<Path> nonRecursive = FileProcessorService.listFilesByExtension(root, ".txt");
            System.out.println("Нерекурсивный обход (Files.list) — найдено " + nonRecursive.size() + " шт.:");
            for (Path p : nonRecursive) {
                System.out.println("  - " + p.getFileName());
            }

            List<Path> recursive = FileProcessorService.walkFilesByExtension(root, ".txt");
            System.out.println("Рекурсивный обход с подпапками (Files.walk) — найдено " + recursive.size() + " шт.:");
            for (Path p : recursive) {
                System.out.println("  - " + root.relativize(p));
            }

        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
        }
    }
}
