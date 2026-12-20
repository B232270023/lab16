package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class TicketPricingSpecTest {
    private final TicketPricing pricing = new TicketPricing();

    @ParameterizedTest
    @ValueSource(ints = {-1, 121})
    void rejectsInvalidAge(int age) {
        assertThrows(IllegalArgumentException.class, () -> pricing.basePrice(age));
    }

    @ParameterizedTest(name = "age {0} costs {1}")
    @CsvSource({
        "0, 0", "1, 0", "4, 0", "5, 0",
        "6, 5000", "7, 5000", "16, 5000", "17, 5000",
        "18, 10000", "19, 10000", "63, 10000", "64, 10000",
        "65, 4000", "66, 4000", "119, 4000", "120, 4000"
    })
    void basePriceAtBoundaries(int age, int expected) {
        assertEquals(expected, pricing.basePrice(age));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0})
    void rejectsNonPositiveGroup(int size) {
        assertThrows(IllegalArgumentException.class, () -> pricing.finalPrice(30, false, size));
    }

    @ParameterizedTest(name = "age {0}, weekend {1}, group {2} costs {3}")
    @CsvSource({
        "30, false, 1, 10000",
        "30, false, 2, 10000",
        "30, false, 8, 10000",
        "30, false, 9, 10000",
        "30, false, 10, 8500",
        "30, false, 11, 8500",
        "30, true, 1, 12000",
        "30, true, 9, 12000",
        "30, true, 10, 10200",
        "30, true, 11, 10200",
        "5, true, 10, 0",
        "12, true, 10, 5100",
        "70, true, 10, 4080"
    })
    void finalPriceByDayAndGroup(int age, boolean weekend, int size, int expected) {
        assertEquals(expected, pricing.finalPrice(age, weekend, size));
    }

    @ParameterizedTest
    @CsvSource({"121, false, 1", "-1, true, 10"})
    void finalPriceRejectsInvalidAge(int age, boolean weekend, int size) {
        assertThrows(IllegalArgumentException.class, () -> pricing.finalPrice(age, weekend, size));
    }
}
