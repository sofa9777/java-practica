import java.io.File;
import java.io.PrintWriter;

public class RgrMain {
    public static void main(String[] args) {
        System.out.println("=== РГР: Контрольная точка 2 — Базовые классы ===");
        System.out.println("Студент: Стрельникова С.Д. | Вариант 16 (Симулятор колл-центра)\n");

        String csvFile = new File("RGR").exists() ? "RGR/calls.csv" : "calls.csv";
        generateTestCsvFile(csvFile);

        CallCenterService service = new CallCenterService();
        
        service.addOperator(new Operator(1, "Оператор Анна"));
        service.addOperator(new Operator(2, "Оператор Иван"));

        try {
            service.loadCallsFromFile(csvFile);
            System.out.println("Загружено звонков в очередь: " + service.getQueueSize());

            
            service.processQueueBasic();

            System.out.println("\n--- Состояние звонков после базовой обработки ---");
            for (Call call : service.getAllCalls()) {
                System.out.println(call);
            }

            System.out.println("\n--- Статистика по операторам ---");
            for (Operator op : service.getOperators()) {
                System.out.println(op);
            }
        } catch (CallCenterException e) {
            System.err.println("[Ошибка РГР]: " + e.getMessage());
        }
    }

    private static void generateTestCsvFile(String fileName) {
        File file = new File(fileName);
        if (file.exists()) return;
        try (PrintWriter pw = new PrintWriter(file)) {
            pw.println("id,arrivalTime,durationSec");
            pw.println("101,2026-10-30T11:00:00,30");
            pw.println("102,2026-10-30T11:02:15,145");
            pw.println("ПОВРЕЖДЕННАЯ_СТРОКА,0,0");
            pw.println("103,2026-10-30T11:05:00,60");
        } catch (Exception e) {
            System.err.println("Ошибка генерации файла: " + e.getMessage());
        }
    }
}
