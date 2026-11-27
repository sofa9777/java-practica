public class App5 {
    public static void main(String[] args) {
        System.out.println("=== Практическая работа №5 ===");
        System.out.println("Студент: Стрельникова Софья Денисовна");
        System.out.println("Группа: БОМ31ПРИ");
        System.out.println("Вариант: 16");
        System.out.println("=============================\n");

        Subscription[] data = new Subscription[] {
                new Music("Яндекс.Музыка", 199.0, true),
                new Music("Spotify", 299.0, false),
                new Video("Кинопоиск", 399.0, 4),
                new Video("Netflix", 799.0, 1),
                new Cloud("Google One", 150.0, 100)
        };

        SubscriptionService service = new SubscriptionService(data);

        System.out.println("--- Демонстрация default-метода ---");
        if (data[0] instanceof Renewable r) {
            r.autoRenewInfo();
        }
        System.out.println();

        SubscriptionService.Calculation anonCalc = new SubscriptionService.Calculation() {
            @Override
            public double calculate(Subscription subscription) {
                return subscription.monthlyCost();
            }
        };

        SubscriptionService.Calculation lambdaCalc = s -> s.monthlyCost();

        double anonSum = service.calculateTotalCost(anonCalc);
        double lambdaSum = service.calculateTotalCost(lambdaCalc);

        System.out.println("--- Сравнение способов реализации Calculation ---");
        System.out.printf("Сумма (Анонимный класс): %.2f руб.%n", anonSum);
        System.out.printf("Сумма (Лямбда-выражение): %.2f руб.%n", lambdaSum);
        System.out.println("Совпадение сумм: " + (anonSum == lambdaSum ? "ДА" : "НЕТ"));
        System.out.println();

        System.out.println("--- Отбор подписок через Selection (effectively final) ---");

        double threshold1 = 300.0;
        System.out.println("Подписки дороже " + threshold1 + " руб.:");
        service.printFiltered(s -> s.monthlyCost() > threshold1);
        System.out.println();

        double threshold2 = 1000.0;
        System.out.println("Подписки дороже " + threshold2 + " руб.:");
        service.printFiltered(s -> s.monthlyCost() > threshold2);
        System.out.println();

        System.out.println("--- Вызов отчета через Runnable (Ссылка на метод) ---");
        Runnable report = service::printReport;
        report.run();
    }
}
