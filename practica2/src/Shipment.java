
public class Shipment {
    
    protected final String id;
    protected final String destination;

    public Shipment(String id, String destination) {
        if (id == null || id.trim().isEmpty() || destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Ошибка: Поля id и destination не могут быть пустыми!");
        }
        this.id = id;
        this.destination = destination;
    }

    public String getId() { return id; }
    public String getDestination() { return destination; }

    public int estimateDays() {
        return 0; 
    }

   
    public final void info() {
        System.out.printf("Груз [%s] -> Направление: %s | Метод доставки: %s | Срок: %d дн.%n", 
                id, destination, getClass().getSimpleName(), estimateDays());
    }
}
