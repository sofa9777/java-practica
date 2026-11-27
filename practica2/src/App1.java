import java.util.List;

public class App1 {
    public static void main(String[] args) {
        System.out.println("=== Практическая работа №3 ===");
        System.out.println("Студент: Стрельникова Софья Денисовна");
        System.out.println("Группа: БОМ31ПРИ");
        System.out.println("Вариант: 16");
        System.out.println("=============================\n");

        MedicineStore store = new MedicineStore();

        
        store.add(new Medicine("Аспирин", 15000, false, 50));       
        store.add(new Medicine("Амоксициллин", 45050, true, 20));  
        store.add(new Medicine("Парацетамол", 7500, false, 100));   
        store.add(new Medicine("Ибупрофен", 12000, false, 80));     
        store.add(new Medicine("Кодеин", 89000, true, 5));         

        System.out.println("--- Содержимое аптечного склада ---");
        store.printAll();
        System.out.println();

        System.out.println("--- Поиск рецептурных препаратов ---");
        List<Medicine> prescriptionList = store.findPrescriptionMedicines();
        for (Medicine med : prescriptionList) {
            System.out.println(med);
        }
        System.out.println();

        System.out.println("--- Удаление препарата 'Кодеин' ---");
        boolean isRemoved = store.removeByName("Кодеин");
        System.out.println("Статус удаления: " + (isRemoved ? "Успешно" : "Не найдено"));
        System.out.println();

        System.out.println("--- Содержимое склада после удаления ---");
        store.printAll();
    }
}
