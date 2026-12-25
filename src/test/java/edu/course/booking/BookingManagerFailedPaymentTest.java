
package edu.course.booking;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingManagerFailedPaymentTest {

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
    void shouldThrowExceptionWhenPaymentFails() {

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
                .thenReturn("");

        // Act & Assert
        assertThrows(
                IllegalStateException.class,
                () -> bookingManager.bookTicket(request)
        );

        // Verify discount calculation
        verify(discountCalculator, times(1))
                .calculateDiscount(CustomerType.NEW, 0, false);

        // Verify availability check
        verify(eventRepository, times(1))
                .isSoldOut("E201");

        // Verify payment with discounted amount
        verify(paymentGateway, times(1))
                .processPayment("C101", 2850);

        // Verify booking was not saved
        verify(eventRepository, never())
                .saveBooking(any(Booking.class));

        // Verify confirmation was not sent
        verify(notificationService, never())
                .sendConfirmation(anyString());
    }
}
