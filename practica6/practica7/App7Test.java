import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

public class App7Test {

    @Test
    public void testStackLifoOrder() {
        MyStack<String> stack = new MyStack<>();
        stack.push("Первый");
        stack.push("Второй");

        assertEquals(2, stack.size());
        assertEquals("Второй", stack.pop());
        assertEquals("Первый", stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    public void testEmptyStackPopThrowsUncheckedException() {
        MyStack<Integer> emptyStack = new MyStack<>();
        assertThrows(NoSuchElementException.class, emptyStack::pop);
    }

    @Test
    public void testFindMinMaxWithExhibits() {
        List<Exhibit> exhibits = List.of(
                new Exhibit("Монета", 1705),
                new Exhibit("Ваза", 500),
                new Exhibit("Грамота", 1917));

        Pair<Exhibit, Exhibit> result = MuseumUtils.findMinMax(exhibits);
        assertEquals(new Exhibit("Ваза", 500), result.getFirst());
        assertEquals(new Exhibit("Грамота", 1917), result.getSecond());
    }

    @Test
    public void testFindMinMaxWithIntegers() {
        List<Integer> numbers = List.of(42, -10, 100, 7);
        Pair<Integer, Integer> result = MuseumUtils.findMinMax(numbers);

        assertEquals(-10, result.getFirst());
        assertEquals(100, result.getSecond());
    }

    @Test
    public void testPecsPushAllAndPopAll() {
        MyStack<Number> numberStack = new MyStack<>();
        
        List<Integer> ints = List.of(10, 20, 30);
        numberStack.pushAll(ints);

        assertEquals(3, numberStack.size());

        
        List<Object> objects = new ArrayList<>();
        numberStack.popAll(objects);

        assertTrue(numberStack.isEmpty());
        assertEquals(List.of(30, 20, 10), objects);
    }
}
