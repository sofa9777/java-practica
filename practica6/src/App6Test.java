import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

public class App6Test {

    @Test
    public void testGoodDrugCreation() throws ExpiredItemException {
        LocalDate futureDate = LocalDate.now().plusDays(10);
        Drug goodDrug = new Drug("Аспирин", futureDate, 50);

        assertEquals("Аспирин", goodDrug.getName());
        assertEquals(50, goodDrug.getQuantity());
    }

    @Test
    public void testExpiredDrugThrowsException() {
        LocalDate pastDate = LocalDate.now().minusDays(10);

        assertThrows(ExpiredItemException.class, () -> {
            new Drug("Старый Анальгин", pastDate, 10);
        });
    }

    @Test
    public void testNegativeQuantityThrowsException() {
        LocalDate futureDate = LocalDate.now().plusDays(10);

        assertThrows(IllegalArgumentException.class, () -> {
            new Drug("Но-Шпа", futureDate, -5);
        });
    }

    @Test
    public void testEmptyNameThrowsException() {
        LocalDate futureDate = LocalDate.now().plusDays(10);

        assertThrows(IllegalArgumentException.class, () -> {
            new Drug("   ", futureDate, 20);
        });
    }
}
