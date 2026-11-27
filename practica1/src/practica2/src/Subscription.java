
public abstract class Subscription {
    protected final String title;
    protected final double baseRate;

    public Subscription(String title, double baseRate) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Ошибка: Название подписки не может быть пустым!");
        }
        if (baseRate < 0) {
            throw new IllegalArgumentException("Ошибка: Базовый тариф не может быть отрицательным!");
        }
        this.title = title;
        this.baseRate = baseRate;
    }

    public String getTitle() {
        return title;
    }

    public double getBaseRate() {
        return baseRate;
    }

    public abstract double monthlyCost();

    @Override
    public String toString() {
        return String.format("Подписка '%s' (Базовый тариф: %.2f руб., Итоговая стоимость: %.2f руб.)",
                title, baseRate, monthlyCost());
    }
}
