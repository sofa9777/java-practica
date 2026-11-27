public class Video extends Subscription implements Renewable, Pausable {
    private final int devicesCount;

    public Video(String title, double baseRate, int devicesCount) {
        super(title, baseRate);
        if (devicesCount <= 0) {
            throw new IllegalArgumentException("Количество устройств должно быть больше нуля!");
        }
        this.devicesCount = devicesCount;
    }

    @Override
    public double monthlyCost() {

        return baseRate * (1 + (devicesCount - 1) * 0.1);
    }

    @Override
    public void renew() {
        System.out.println("Видеоподписка '" + title + "' продлена.");
    }

    @Override
    public void pause() {
        System.out.println("Видеоподписка '" + title + "' приостановлена.");
    }

    @Override
    public void resume() {
        System.out.println("Видеоподписка '" + title + "' возобновлена.");
    }
}
