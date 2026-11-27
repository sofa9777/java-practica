import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class App7 {
    public static void main(String[] args) {
        System.out.println("=== Практическая работа №7. Дженерики ===");
        System.out.println("Студент: Стрельникова С.Д. | Вариант: 16 (Музей)\n");

        MyStack<Exhibit> museumStack = new MyStack<>();
        List<Exhibit> incomingExhibits = List.of(
                new Exhibit("Античная амфора", -350),
                new Exhibit("Картина 'Восход'", 1890),
                new Exhibit("Рыцарский шлем", 1420));

        museumStack.pushAll(incomingExhibits);
        System.out.println("Загружено экспонатов в стек: " + museumStack.size());
        System.out.println("Верхний экспонат на разгрузку (peek): " + museumStack.peek());

        Pair<Exhibit, Exhibit> exhibitMinMax = MuseumUtils.findMinMax(incomingExhibits);
        System.out.println("Самый древний и самый новый экспонат: " + exhibitMinMax);

        List<Object> archive = new ArrayList<>();
        museumStack.popAll(archive);
        System.out.println("Выгружено в архив (порядок LIFO): " + archive + "\n");

        MyStack<Integer> inventoryNumbers = new MyStack<>();
        inventoryNumbers.push(504);
        inventoryNumbers.push(102);
        inventoryNumbers.push(899);

        List<Integer> numbersList = List.of(504, 102, 899);
        Pair<Integer, Integer> numMinMax = MuseumUtils.findMinMax(numbersList);
        System.out.println("Инвентарные номера (min и max): " + numMinMax);
        System.out.println("Извлечён верхний номер (pop): " + inventoryNumbers.pop() + "\n");

        try {
            MyStack<String> emptyStack = new MyStack<>();
            emptyStack.pop();
        } catch (NoSuchElementException e) {
            System.out.println("[Перехвачено ожидаемое исключение]: " + e.getMessage());
        }
    }
}
