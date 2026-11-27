public class App5Test {

    public static void main(String[] args) {
        System.out.println("=== ЗАПУСК UNIT-ТЕСТОВ (ПРАКТИКА 5) ===");
        int passed = 0;
        int failed = 0;

        try {
            Music music = new Music("Тест Музыка", 200.0, true);

            assertEquals(300.0, music.monthlyCost());
            System.out.println("Тест 1 (Music) пройден успешно!");
            passed++;
        } catch (Throwable e) {
            System.out.println("Тест 1 (Music) ПРОВАЛЕН: " + e.getMessage());
            failed++;
        }

        try {
            Video video = new Video("Тест Видео", 400.0, 3);

            assertEquals(480.0, video.monthlyCost());
            System.out.println("Тест 2 (Video) пройден успешно!");
            passed++;
        } catch (Throwable e) {
            System.out.println("Тест 2 (Video) ПРОВАЛЕН: " + e.getMessage());
            failed++;
        }

        try {

            new Music("Сбой", -50.0, false);
            System.out.println("Тест 3 (Валидация) ПРОВАЛЕН: Ошибка не выброшена!");
            failed++;
        } catch (IllegalArgumentException e) {
            System.out.println("Тест 3 (Валидация отрицательной цены) пройден успешно!");
            passed++;
        }

        try {
            new Cloud("", 100.0, 50);
            System.out.println("Тест 4 (Валидация имени) ПРОВАЛЕН: Ошибка не выброшена!");
            failed++;
        } catch (IllegalArgumentException e) {
            System.out.println("Тест 4 (Валидация пустого имени) пройден успешно!");
            passed++;
        }

        System.out.println("\n=======================================");
        System.out.printf("ИТОГ: Пройдено тестов: %d | Провалено: %d%n", passed, failed);
        System.out.println("=======================================");
    }

    private static void assertEquals(double expected, double actual) {
        if (Math.abs(expected - actual) > 1e-9) {
            throw new AssertionError(String.format("Ожидалось %.2f, но получено %.2f", expected, actual));
        }
    }
}
