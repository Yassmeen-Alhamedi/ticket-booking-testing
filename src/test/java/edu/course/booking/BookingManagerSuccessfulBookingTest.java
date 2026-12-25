
package edu.course.booking;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.ArgumentCaptor;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingManagerSuccessfulBookingTest {

    @Mock
    private IEventRepository eventRepository;

    @Mock
    private IPaymentGateway paymentGateway;

    @Mock
    private INotificationService notificationService;

    @Mock
    private DiscountCalculator discountCalculator;

    @InjectMocks
    private BookingManager bookingManager;

    @Test
    void shouldBookTicketSuccessfullyWithDiscount() {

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

        when(discountCalculator.calculateDiscount(
                CustomerType.NEW, 0, false))
                .thenReturn(5);

        when(eventRepository.isSoldOut("E201"))
                .thenReturn(false);

        when(paymentGateway.processPayment("C101", 2850))
                .thenReturn("TX123");

        // Act
        String result = bookingManager.bookTicket(request);

        // Assert: Verify transaction ID
        assertEquals("TX123", result);

        // Verify discount calculation
        verify(discountCalculator, times(1))
                .calculateDiscount(CustomerType.NEW, 0, false);

        // Verify event availability
        verify(eventRepository, times(1))
                .isSoldOut("E201");

        // Verify payment uses the discounted amount
        verify(paymentGateway, times(1))
                .processPayment("C101", 2850);

        // Verify booking was saved
        ArgumentCaptor<Booking> captor =
                ArgumentCaptor.forClass(Booking.class);

        verify(eventRepository, times(1))
                .saveBooking(captor.capture());

        Booking savedBooking = captor.getValue();

        assertEquals("C101", savedBooking.getCustomerId());
        assertEquals("E201", savedBooking.getEventId());
        assertEquals(2, savedBooking.getTicketQuantity());

        // The saved booking must contain the final discounted amount
        assertEquals(2850, savedBooking.getTotalAmountInCents());

        assertEquals("TX123", savedBooking.getTransactionId());

        // Verify confirmation
        verify(notificationService, times(1))
                .sendConfirmation("C101");
    }
}
