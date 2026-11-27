import java.util.Objects;

public class Bag {
    private final String tag;
    private final String flight;
    private final double weight;
    private final boolean fragile;

    public Bag(String tag, String flight, double weight, boolean fragile) {
        this.tag = tag;
        this.flight = flight;
        this.weight = weight;
        this.fragile = fragile;
    }

    public String getTag() {
        return tag;
    }

    public String getFlight() {
        return flight;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isFragile() {
        return fragile;
    }

    @Override
    public String toString() {
        return String.format("Bag{tag='%s', flight='%s', weight=%.1f кг, fragile=%s}",
                tag, flight, weight, fragile ? "да (1)" : "нет (0)");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Bag bag = (Bag) o;
        return Double.compare(bag.weight, weight) == 0
                && fragile == bag.fragile
                && Objects.equals(tag, bag.tag)
                && Objects.equals(flight, bag.flight);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tag, flight, weight, fragile);
    }
}
