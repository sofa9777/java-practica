import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;

public class App8Test {

    private List<Bag> sampleBags() {
        return List.of(
                new Bag("BG-1", "SU-100", 10.0, false),
                new Bag("BG-2", "SU-100", 25.0, true),
                new Bag("BG-3", "S7-200", 30.0, false),
                new Bag("BG-4", "DP-300", 15.0, false));
    }

    @Test
    public void testGroupByFlight() {
        Map<String, List<Bag>> grouped = BagService.groupByFlight(sampleBags());
        assertEquals(3, grouped.size());
        assertEquals(2, grouped.get("SU-100").size());
    }

    @Test
    public void testUniqueFragileSet() {
        Set<Boolean> flags = BagService.getUniqueFragileFlags(sampleBags());
        assertEquals(2, flags.size());
        assertTrue(flags.contains(true));
        assertTrue(flags.contains(false));
    }

    @Test
    public void testTop3ByWeightDescending() {
        Comparator<Bag> comp = Comparator.comparingDouble(Bag::getWeight).reversed();
        List<Bag> top3 = BagService.getTop3ByWeight(sampleBags(), comp);

        assertEquals(3, top3.size());
        assertEquals("BG-3", top3.get(0).getTag()); // 30.0 кг
        assertEquals("BG-2", top3.get(1).getTag()); // 25.0 кг
        assertEquals("BG-4", top3.get(2).getTag()); // 15.0 кг
    }

    @Test
    public void testSumCalculationAndEmptyList() {
        Calculation<Bag> calc = Bag::getWeight;
        assertEquals(80.0, BagService.sum(sampleBags(), calc), 0.001);
        assertEquals(0.0, BagService.sum(List.of(), calc), 0.001);
    }
}
