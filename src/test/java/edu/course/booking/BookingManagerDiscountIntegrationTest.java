
package edu.course.booking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.ArgumentCaptor;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingManagerDiscountIntegrationTest {

    @Mock
    private IEventRepository eventRepository;

    @Mock
    private IPaymentGateway paymentGateway;

    @Mock
    private INotificationService notificationService;

    private BookingManager bookingManager;

    @BeforeEach
    void setUp() {
        // Use the real DiscountCalculator
        bookingManager = new BookingManager(
                eventRepository,
                paymentGateway,
                notificationService,
                new DiscountCalculator()
        );
    }

    @Test
    void shouldPassDiscountedAmountToPaymentGateway() {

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

        when(eventRepository.isSoldOut("E201"))
                .thenReturn(false);

        when(paymentGateway.processPayment("C101", 2850))
                .thenReturn("TX123");

        // Act
        String result = bookingManager.bookTicket(request);

        // Assert
        assertEquals("TX123", result);

        // Verify that payment receives 2850 instead of 3000
        verify(paymentGateway, times(1))
                .processPayment("C101", 2850);

        // Verify that the saved booking contains the discounted amount
        ArgumentCaptor<Booking> captor =
                ArgumentCaptor.forClass(Booking.class);

        verify(eventRepository).saveBooking(captor.capture());

        Booking savedBooking = captor.getValue();

        assertEquals(2850, savedBooking.getTotalAmountInCents());

        // Verify confirmation
        verify(notificationService)
                .sendConfirmation("C101");
    }
}
