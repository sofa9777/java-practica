import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

public class BagService {

    public static void ensureFileExists(String filePath) {
        File file = new File(filePath);
        if (file.exists())
            return;
        try (PrintWriter pw = new PrintWriter(file)) {
            pw.println("BG-101;SU-1712;23.5;0");
            pw.println("BG-102;SU-1712;14.2;1");
            pw.println("BG-103;S7-3045;31.0;0");
            pw.println("BG-104;S7-3045;8.5;1");
            pw.println("BG-105;SU-1712;19.8;0");
            pw.println("BG-106;DP-404;10.0;0");
            pw.println("BG-107;DP-404;27.4;1");
            pw.println("BG-108;S7-3045;15.6;0");
            pw.println("BG-109;FV-6011;32.5;1");
            pw.println("BG-110;FV-6011;12.1;0");
            pw.println("BG-111;DP-404;21.3;0");
            pw.println("BG-112;SU-1712;9.4;1");
            pw.println("БИТАЯ_СТРОКА_БЕЗ_РАЗДЕЛИТЕЛЕЙ");
            pw.println("BG-999;SU-1712;НЕ_ЧИСЛО;5");
        } catch (IOException e) {
            System.err.println("Не удалось создать файл данных: " + e.getMessage());
        }
    }

    public static List<Bag> readBags(String filePath) { //читает файл построчно через BufferedReader
        List<Bag> bags = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNum = 0;
            while ((line = br.readLine()) != null) {
                lineNum++;
                if (line.trim().isEmpty())
                    continue;

                String[] parts = line.split(";");
                if (parts.length != 4) {
                    System.out.println("[Пропуск битой строки №" + lineNum + "]: неверное число полей -> " + line);
                    continue;
                }

                try {
                    String tag = parts[0].trim();
                    String flight = parts[1].trim();
                    double weight = Double.parseDouble(parts[2].trim());
                    int fragileCode = Integer.parseInt(parts[3].trim());

                    if (tag.isEmpty() || flight.isEmpty() || weight <= 0 || (fragileCode != 0 && fragileCode != 1)) {
                        throw new IllegalArgumentException("некорректные значения полей");
                    }

                    boolean fragile = (fragileCode == 1);
                    bags.add(new Bag(tag, flight, weight, fragile));
                } catch (Exception e) {
                    System.out.println("[Пропуск битой строки №" + lineNum + "]: ошибка формата (" + e.getMessage()
                            + ") -> " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
        }
        return bags;
    }

    public static Map<String, List<Bag>> groupByFlight(List<Bag> bags) {
        Map<String, List<Bag>> grouped = new HashMap<>();
        for (Bag bag : bags) {
            String flight = bag.getFlight();
            if (!grouped.containsKey(flight)) {
                grouped.put(flight, new ArrayList<>());
            }
            grouped.get(flight).add(bag);
        }
        return grouped;
    }

    public static Set<Boolean> getUniqueFragileFlags(List<Bag> bags) {
        Set<Boolean> uniqueFlags = new HashSet<>();
        for (Bag bag : bags) {
            uniqueFlags.add(bag.isFragile());
        }
        return uniqueFlags;
    }

    public static List<Bag> getTop3ByWeight(List<Bag> bags, Comparator<Bag> comparator) {
        List<Bag> copy = new ArrayList<>(bags);
        copy.sort(comparator);

        List<Bag> top3 = new ArrayList<>();
        int limit = Math.min(3, copy.size());
        for (int i = 0; i < limit; i++) {
            top3.add(copy.get(i));
        }
        return top3;
    }

    public static List<Bag> filterBags(List<Bag> bags, Predicate<Bag> predicate) {
        List<Bag> result = new ArrayList<>();
        for (Bag bag : bags) {
            if (predicate.test(bag)) {
                result.add(bag);
            }
        }
        return result;
    }

    public static <T> double sum(List<T> values, Calculation<T> calculation) {
        if (values == null || values.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (T item : values) {
            total += calculation.calculate(item);
        }
        return total;
    }
}
