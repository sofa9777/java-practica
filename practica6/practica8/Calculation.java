@FunctionalInterface
public interface Calculation<T> {
    double calculate(T value); //принимает объект любого типа и возвращает число
}
//принимает объект любого типа Т и возвращает число double