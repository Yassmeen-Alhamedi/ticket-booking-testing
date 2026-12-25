
package edu.course.booking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookingRequestTest {

    @Test
    void shouldCreateBookingRequestWithValidData() {

        // Arrange
        BookingRequest request = new BookingRequest(
                "C101",
                "E201",
                2,
                1500,
                CustomerType.NEW,
                0,
                false
        );

        // Assert - Milestone 1 fields
        assertEquals("C101", request.getCustomerId());
        assertEquals("E201", request.getEventId());
        assertEquals(2, request.getTicketQuantity());
        assertEquals(1500, request.getPricePerTicketInCents());

        // Assert - Milestone 2 fields
        assertEquals(CustomerType.NEW, request.getCustomerType());
        assertEquals(0, request.getTotalOrdersInLastYear());
        assertFalse(request.isSubscribedToNewsletter());
    }
}
