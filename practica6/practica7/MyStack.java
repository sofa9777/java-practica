import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

public class MyStack<T> { //стек работает с любым типом Т
    private final List<T> elements = new ArrayList<>(); //вершина стека - конец списка динамический список)

    public void push(T item) { //добавляет в конец списка
        elements.add(item);
    }

    public T pop() { //удаляет верхний элемент
        if (isEmpty()) {
            throw new NoSuchElementException("Ошибка: Стек пуст, невозможно извлечь элемент (pop)!");
        }
        return elements.remove(elements.size() - 1);
    }

    public T peek() { //подсматривает верхний элемент.не удаляет его
        if (isEmpty()) {
            throw new NoSuchElementException("Ошибка: Стек пуст, невозможно посмотреть вершину (peek)!");
        }
        return elements.get(elements.size() - 1);
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    public int size() {
        return elements.size();
    }

    public void pushAll(Iterable<? extends T> source) {
        for (T item : source) {
            push(item);
        }
    }

    public void popAll(Collection<? super T> destination) {
        while (!isEmpty()) {
            destination.add(pop());
        }
    }
}
