import java.util.ArrayList;
import java.util.List;

public class MedicineStore {
    
    private final List<Medicine> medicines = new ArrayList<>();

    
    public void add(Medicine medicine) {
        if (medicine == null)
            return;
        medicines.add(medicine);
    }

    
    public void printAll() {
        if (medicines.isEmpty()) {
            System.out.println("Хранилище пусто.");
            return;
        }
        for (Medicine med : medicines) {
            System.out.println(med);
        }
    }

    
    public List<Medicine> findPrescriptionMedicines() {
        List<Medicine> result = new ArrayList<>();
        for (Medicine med : medicines) {
            if (med.isPrescription()) { 
                result.add(med);
            }
        }
        return result;
    }

    
    public boolean removeByName(String name) {
        return medicines.removeIf(med -> med.getName().equalsIgnoreCase(name));
    }
}
