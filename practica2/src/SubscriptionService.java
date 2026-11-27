public class SubscriptionService {
    private final Subscription[] array;

    public SubscriptionService(Subscription[] array) {
        this.array = array;
    }

    @FunctionalInterface
    public interface Calculation {
        double calculate(Subscription subscription);
    }

    @FunctionalInterface
    public interface Selection {
        boolean test(Subscription subscription);
    }

    public double calculateTotalCost(Calculation calc) {
        double total = 0;
        for (Subscription s : array) {
            total += calc.calculate(s);
        }
        return total;
    }

    public void printFiltered(Selection filter) {
        boolean found = false;
        for (Subscription s : array) {
            if (filter.test(s)) {
                System.out.println(" - " + s);
                found = true;
            }
        }
        if (!found) {
            System.out.println(" [Нет подписок, удовлетворяющих критерию отбора]");
        }
    }

    public void printReport() {
        System.out.println("--- ОТЧЕТ СЕРВИСНОЙ СЛУЖБЫ ПОДПИСОК ---");
        for (Subscription s : array) {
            System.out.printf("Подписка: %-15s | Итоговая стоимость: %.2f руб.%n", s.getTitle(), s.monthlyCost());
        }
    }
}
