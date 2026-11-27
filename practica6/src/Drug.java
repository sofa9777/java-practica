import java.time.LocalDate;

public class Drug {
    private final String name;
    private final LocalDate expiryDate;
    private final int quantity;

    public Drug(String name, LocalDate expiryDate, int quantity) throws ExpiredItemException {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Ошибка: Название лекарства не может быть пустым!");
        }
        if (expiryDate.isBefore(LocalDate.now())) {
            throw new ExpiredItemException(
                    String.format("Ошибка: Лекарство '%s' просрочено! Срок годности %s уже истёк.",
                            name, expiryDate));
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Ошибка: Количество должно быть строго больше нуля!");
        }
        this.name = name;
        this.expiryDate = expiryDate;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return String.format("Drug{name='%s', expiryDate=%s, quantity=%d}", name, expiryDate, quantity);
    }
}
