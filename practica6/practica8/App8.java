import java.io.File;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class App8 {
    public static void main(String[] args) {
        System.out.println("=== Практическая работа №8. Коллекции и функциональные интерфейсы ===");
        System.out.println("Студент: Стрельникова С.Д. | Вариант: 16 (bags)\n");

        String filePath = new File("practica8").exists() ? "practica8/bags.txt" : "bags.txt";
        BagService.ensureFileExists(filePath);

        System.out.println("--- 1. Чтение данных из файла ---");
        List<Bag> allBags = BagService.readBags(filePath);
        System.out.println("Успешно загружено единиц багажа: " + allBags.size() + "\n");

        System.out.println("--- 2. Группировка по рейсу (Map<String, List<Bag>>) ---");
        Map<String, List<Bag>> byFlight = BagService.groupByFlight(allBags);
        for (Map.Entry<String, List<Bag>> entry : byFlight.entrySet()) {
            System.out.println("Рейс " + entry.getKey() + " -> количество мест: " + entry.getValue().size());
        }
        System.out.println();

        System.out.println("--- 3. Уникальные значения поля fragile (Set<Boolean>) ---");
        Set<Boolean> uniqueFragile = BagService.getUniqueFragileFlags(allBags);
        System.out.println("Уникальные значения fragile: " + uniqueFragile);
        System.out.println("Размер Set (" + uniqueFragile.size() + ") vs Размер List (" + allBags.size() + ")\n");

        System.out.println("--- 4. Топ-3 самых тяжёлых места багажа (weight ↓) ---");
        Comparator<Bag> weightDescComparator = Comparator.comparingDouble(Bag::getWeight).reversed();
        List<Bag> top3 = BagService.getTop3ByWeight(allBags, weightDescComparator);
        for (int i = 0; i < top3.size(); i++) {
            System.out.println((i + 1) + " место: " + top3.get(i));
        }
        System.out.println();

        System.out.println("--- 5. Отбор по Predicate<Bag> и вывод через Function + Consumer ---");

        double threshold1 = 20.0;
        Predicate<Bag> heavyBagPredicate = bag -> bag.getWeight() > threshold1;
        List<Bag> heavyBags = BagService.filterBags(allBags, heavyBagPredicate);

        Function<Bag, String> bagFormatter = bag -> String.format("Бирка: %s | Вес: %.1f кг", bag.getTag(),
                bag.getWeight());

        Consumer<String> printer = System.out::println;

        System.out.println("Багаж тяжелее " + threshold1 + " кг (найдено: " + heavyBags.size() + "):");
        for (Bag bag : heavyBags) {
            String reportLine = bagFormatter.apply(bag);
            printer.accept(reportLine);
        }

        double threshold2 = 50.0;
        Predicate<Bag> superHeavyPredicate = bag -> bag.getWeight() > threshold2;
        List<Bag> emptyFilteredBags = BagService.filterBags(allBags, superHeavyPredicate);
        System.out.println("\nБагаж тяжелее " + threshold2 + " кг (найдено: " + emptyFilteredBags.size()
                + " — пустой результат)\n");

        System.out.println("--- 6. Суммирование веса через Calculation<Bag> ---");
        Calculation<Bag> weightExtractor = bag -> bag.getWeight();

        double totalWeight = BagService.sum(allBags, weightExtractor);
        double heavyWeight = BagService.sum(heavyBags, weightExtractor);
        double emptyWeight = BagService.sum(emptyFilteredBags, weightExtractor);

        System.out.printf("Общий вес всего багажа (%d шт.): %.1f кг%n", allBags.size(), totalWeight);
        System.out.printf("Вес отобранного тяжёлого багажа (%d шт.): %.1f кг%n", heavyBags.size(), heavyWeight);
        System.out.printf("Вес пустого списка (%d шт.): %.1f кг%n", emptyFilteredBags.size(), emptyWeight);
    }
}
