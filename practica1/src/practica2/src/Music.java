public class Music extends Subscription implements Renewable, Pausable {
    private final boolean highQuality;

    public Music(String title, double baseRate, boolean highQuality) {
        super(title, baseRate);
        this.highQuality = highQuality;
    }

    @Override
    public double monthlyCost() {

        return baseRate + (highQuality ? 100.0 : 0.0);
    }

    @Override
    public void renew() {
        System.out.println("Подписка на музыку '" + title + "' продлена.");
    }

    @Override
    public void pause() {
        System.out.println("Подписка на музыку '" + title + "' поставлена на паузу.");
    }

    @Override
    public void resume() {
        System.out.println("Подписка на музыку '" + title + "' возобновлена.");
    }
}
