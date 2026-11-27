
public class Ground extends Shipment {
    private final double weight; 

    public Ground(String id, String destination, double weight) {
        super(id, destination); 
        if (weight <= 0) {
            throw new IllegalArgumentException("Ошибка: Вес должен быть больше нуля!");
        }
        this.weight = weight;
    }

    public double getWeight() { return weight; }

    @Override
    public int estimateDays() {
        
        return weight > 1000 ? 10 : 5;
    }
}
