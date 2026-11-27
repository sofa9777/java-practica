import java.util.Iterator;

public class MuseumUtils {

    public static <T extends Comparable<? super T>> Pair<T, T> findMinMax(Iterable<? extends T> items) {
        Iterator<? extends T> iterator = items.iterator();
        if (!iterator.hasNext()) {
            throw new IllegalArgumentException("Коллекция пуста, невозможно найти min и max!");
        }

        T min = iterator.next();
        T max = min;

        while (iterator.hasNext()) {
            T current = iterator.next();
            if (current.compareTo(min) < 0) {
                min = current;
            }
            if (current.compareTo(max) > 0) {
                max = current;
            }
        }

        return Pair.of(min, max);
    }
}
