import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class App6 {
    private static boolean debugMode = false;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Практическая работа №6 ===");
        System.out.println("Студент: Стрельникова Софья Денисовна");
        System.out.println("Группа: БОМ31ПРИ | Вариант: 16");
        System.out.println("=============================");

        while (true) {
            System.out.println("\nДоступные команды: [addLot] [parseQty] [debug] [exit]");
            System.out.print("Введите команду: ");
            String command = scanner.next().trim();

            try {
                if (command.equalsIgnoreCase("exit")) {
                    System.out.println("Завершение работы программы. До свидания!");
                    break;
                } else if (command.equalsIgnoreCase("addLot")) {
                    executeAddLot(scanner);
                } else if (command.equalsIgnoreCase("parseQty")) {
                    executeParseQty(scanner);
                } else if (command.equalsIgnoreCase("debug")) {
                    debugMode = !debugMode;
                    System.out.println("Режим DEBUG теперь: " + (debugMode ? "ВКЛЮЧЕН" : "ВЫКЛЮЧЕН"));
                } else {
                    System.out.println("Неизвестная команда! Попробуйте еще раз.");
                }
            } catch (Throwable e) {
                printError(e);
            }
        }
        scanner.close();
    }

    private static void executeAddLot(Scanner scanner) throws ExpiredItemException {
        System.out.print("Введите название лекарства: ");
        String name = scanner.next();
        System.out.print("Введите срок годности (ГГГГ-ММ-ДД): ");
        String dateStr = scanner.next();
        System.out.print("Введите количество: ");
        String qtyStr = scanner.next();

        int qty = parseQuantityString(qtyStr);
        LocalDate expiryDate;
        try {
            expiryDate = LocalDate.parse(dateStr);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Ошибка: Неверный формат даты! Используйте ГГГГ-ММ-ДД.", e);
        }

        Drug drug = new Drug(name, expiryDate, qty);
        System.out.println("Успешно добавлено: " + drug);
        LogService.logMessage("Добавлена партия лекарства: " + drug);
    }

    private static void executeParseQty(Scanner scanner) {
        System.out.print("Введите строку количества для разбора: ");
        String input = scanner.next();
        int qty = parseQuantityString(input);
        System.out.println("Строка успешно разобрана! Получено количество: " + qty);
        LogService.logMessage(String.format("Успешно разобрано количество '%s' -> %d", input, qty));
    }

    private static int parseQuantityString(String input) {
        try {
            int val = Integer.parseInt(input);
            if (val <= 0) {
                throw new IllegalArgumentException("Количество должно быть положительным числом!");
            }
            return val;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Ошибка разбора: Строка '" + input + "' не является целым числом!", e);
        }
    }

    private static void printError(Throwable e) {
        System.out.println("[ОШИБКА]: " + e.getMessage());
        if (e.getCause() != null) {
            System.out.println("Первопричина (Cause): " + e.getCause());
        }
        if (debugMode) {
            System.out.println("\n--- НАЧАЛО СТЭК-ТРЕЙСА (DEBUG) ---");
            e.printStackTrace(System.out);
            System.out.println("--- КОНЕЦ СТЭК-ТРЕЙСА ---\n");
        }
    }
}
