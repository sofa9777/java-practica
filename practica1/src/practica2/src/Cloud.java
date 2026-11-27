public class Cloud extends Subscription implements Renewable {
    private final int gigabytes;

    public Cloud(String title, double baseRate, int gigabytes) {
        super(title, baseRate);
        if (gigabytes <= 0) {
            throw new IllegalArgumentException("Объем хранилища должен быть больше нуля!");
        }
        this.gigabytes = gigabytes;
    }

    @Override
    public double monthlyCost() {

        return baseRate + (gigabytes * 2.0);
    }

    @Override
    public void renew() {
        System.out.println("Облачное хранилище '" + title + "' продлено.");
    }
}
