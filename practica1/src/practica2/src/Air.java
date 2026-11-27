
public class Air extends Shipment {
    private final boolean priority; 

    public Air(String id, String destination, boolean priority) {
        super(id, destination);
        this.priority = priority;
    }

    public boolean isPriority() { return priority; }

    @Override
    public int estimateDays() {
        return priority ? 1 : 3;
    }
}
