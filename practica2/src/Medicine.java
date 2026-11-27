import java.util.Objects;

public class Medicine {
    private final String name;
    private final int price; // Вернули имя strictly по методичке, но тип оставили целым (int) для копеек
    private final boolean prescription;
    private final int stock;

    public Medicine(String name, int price, boolean prescription, int stock) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Ошибка: Название лекарства не может быть пустым!");
        }
         
        if (price <= 0) {
            throw new IllegalArgumentException("Ошибка: Цена должна быть строго больше нуля!");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("Ошибка: Количество на складе не может быть отрицательным!");
        }
        this.name = name;
        this.price = price;
        this.prescription = prescription;
        this.stock = stock;
    }

    public String getName() { return name; }
    
    
    public int getPrice() { return price; }
    
    
    public double getPriceInRubles() { return price / 100.0; }

    public boolean isPrescription() { return prescription; }
    public int getStock() { return stock; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Medicine medicine = (Medicine) o;
        
        return price == medicine.price && 
               prescription == medicine.prescription && 
               stock == medicine.stock && 
               Objects.equals(name, medicine.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, prescription, stock);
    }

    @Override
    public String toString() {
        
        return String.format("Medicine{name='%s', price=%d руб. %02d коп., prescription=%b, stock=%d}", 
                name, price / 100, price % 100, prescription, stock);
    }
}
