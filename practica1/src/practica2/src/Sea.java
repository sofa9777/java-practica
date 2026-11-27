
public class Sea extends Shipment {
    private final String container; 

    public Sea(String id, String destination, String container) {
        super(id, destination);
        if (container == null || container.trim().isEmpty()) {
            throw new IllegalArgumentException("Ошибка: Номер контейнера не может быть пустым!");
        }
        this.container = container;
    }

    public String getContainer() { return container; }

    @Override
    public int estimateDays() {
        return 30;
    }
}
