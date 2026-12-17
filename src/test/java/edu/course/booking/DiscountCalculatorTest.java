package edu.course.booking;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class DiscountCalculatorTest {

    private final DiscountCalculator calculator = new DiscountCalculator();

    @ParameterizedTest(name = "{0}, {1} orders, newsletter={2} -> {3}%")
    @CsvSource({
            "NEW, 0, true, 7",
            "NEW, 9, false, 5",
            "REGULAR, 5, true, 10",
            "REGULAR, 10, false, 13",
            "PREMIUM, 10, true, 15",
            "PREMIUM, 3, false, 10"
    })
    void shouldCalculateDiscountForFeasiblePairs(
            CustomerType type, int orders, boolean newsletter, int expected) {

        assertEquals(expected,
                calculator.calculateDiscount(type, orders, newsletter));
    }

    @Test
    void shouldRejectNewCustomerWithTenOrMoreOrders() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDiscount(CustomerType.NEW, 10, false));
    }

    @Test
    void shouldRejectNegativeOrderCount() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDiscount(CustomerType.REGULAR, -1, false));
    }

    @Test
    void shouldRejectNullCustomerType() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDiscount(null, 0, false));
    }

    @Test
    void shouldCapDiscountAtFifteenPercent() {
        // 5 + 2 + 5 + 5 = 17, capped to 15
        assertEquals(15, calculator.calculateDiscount(CustomerType.PREMIUM, 100, true));
    }

    @Test
    void shouldAllowExactlyFifteenPercentWithoutCapping() {
        // 5 + 2 + 3 + 5 = 15
        assertEquals(15, calculator.calculateDiscount(CustomerType.REGULAR, 10, true));
    }
}