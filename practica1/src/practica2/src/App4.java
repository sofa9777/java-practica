import java.util.ArrayList;
import java.util.List;

public class App4 {
    public static void main(String[] args) {
        System.out.println("=== Практическая работа №4 ===");
        System.out.println("Студент: Стрельникова Софья Денисовна"); 
        System.out.println("Группа: БОМ31ПРИ");
        System.out.println("Вариант: 16");
        System.out.println("=============================\n");

        List<Shipment> shipments = new ArrayList<>();
        shipments.add(new Ground("GR-01", "Москва", 150.0));
        shipments.add(new Ground("GR-02", "Владивосток", 2500.0));
        shipments.add(new Air("AR-05", "Сочи", true));
        shipments.add(new Air("AR-06", "Новосибирск", false));
        shipments.add(new Sea("SE-99", "Санкт-Петербург", "CONT-100234"));

        System.out.println("--- Полиморфный вывод информации о грузах (info()) ---");
        for (Shipment s : shipments) {
            s.info();
        }
        System.out.println();

        System.out.println("--- Точечная обработка авиадоставки (instanceof) ---");
        for (Shipment s : shipments) {
            checkAirPriority(s);
        }
    }

    private static void checkAirPriority(Shipment shipment) {
        if (shipment instanceof Air air) {
            System.out.printf("Обнаружен авиагруз %s. Статус приоритета: %s%n", 
                    air.getId(), (air.isPriority() ? "ВЫСОКИЙ (Срочно)" : "Обычный"));
        }
    }
}
