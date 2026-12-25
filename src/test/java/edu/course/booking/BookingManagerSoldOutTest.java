
package edu.course.booking;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingManagerSoldOutTest {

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
    void shouldThrowExceptionWhenEventIsSoldOut() {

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
                .thenReturn(true);

        // Act & Assert
        assertThrows(
                EventSoldOutException.class,
                () -> bookingManager.bookTicket(request)
        );

        // Verify discount calculation
        verify(discountCalculator, times(1))
                .calculateDiscount(CustomerType.NEW, 0, false);

        // Verify event availability was checked
        verify(eventRepository, times(1))
                .isSoldOut("E201");

        // Payment must not be processed
        verify(paymentGateway, never())
                .processPayment(anyString(), anyInt());

        // Booking must not be saved
        verify(eventRepository, never())
                .saveBooking(any(Booking.class));

        // Confirmation must not be sent
        verify(notificationService, never())
                .sendConfirmation(anyString());
    }
}
