package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TicketPricingPropertyTest {
    private final TicketPricing pricing = new TicketPricing();

    @Test
    void weekendAddsOneFifthAtEveryAge() {
        for (int age = 0; age <= 120; age++) {
            int weekday = pricing.finalPrice(age, false, 1);
            int weekend = pricing.finalPrice(age, true, 1);
            assertTrue(weekday >= 0, "Negative fare for age " + age);
            assertEquals(6 * weekday, 5 * weekend, "Weekend rate for age " + age);
        }
    }

    @Test
    void tenPersonRateAppliesOnceForBothDayTypes() {
        for (int age = 0; age <= 120; age++) {
            for (boolean weekend : new boolean[] {false, true}) {
                String context = "age=" + age + ", weekend=" + weekend;
                int nine = pricing.finalPrice(age, weekend, 9);
                int ten = pricing.finalPrice(age, weekend, 10);
                assertTrue(ten >= 0 && ten <= nine, context);
                assertEquals(17 * nine, 20 * ten, context);
                assertEquals(ten, pricing.finalPrice(age, weekend, Integer.MAX_VALUE), context);
            }
        }
    }
}
