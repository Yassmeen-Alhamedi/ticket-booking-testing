
package edu.course.booking;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
class BookingManagerInvalidRequestTest {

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

    @ParameterizedTest
    @MethodSource("invalidRequests")
    void shouldRejectInvalidRequestWithoutTouchingDependencies(
            BookingRequest request) {

        assertThrows(
                IllegalArgumentException.class,
                () -> bookingManager.bookTicket(request)
        );

        verifyNoInteractions(
                eventRepository,
                paymentGateway,
                notificationService,
                discountCalculator
        );
    }

    static Stream<BookingRequest> invalidRequests() {

        return Stream.of(

                // Null customer ID
                new BookingRequest(
                        null, "E201", 2, 1500,
                        CustomerType.NEW, 0, false
                ),

                // Blank customer ID
                new BookingRequest(
                        " ", "E201", 2, 1500,
                        CustomerType.NEW, 0, false
                ),

                // Null event ID
                new BookingRequest(
                        "C101", null, 2, 1500,
                        CustomerType.NEW, 0, false
                ),

                // Blank event ID
                new BookingRequest(
                        "C101", " ", 2, 1500,
                        CustomerType.NEW, 0, false
                ),

                // Ticket quantity below minimum
                new BookingRequest(
                        "C101", "E201", 0, 1500,
                        CustomerType.NEW, 0, false
                ),

                // Ticket quantity above maximum
                new BookingRequest(
                        "C101", "E201", 6, 1500,
                        CustomerType.NEW, 0, false
                ),

                // Zero ticket price
                new BookingRequest(
                        "C101", "E201", 2, 0,
                        CustomerType.NEW, 0, false
                ),

                // Negative ticket price
                new BookingRequest(
                        "C101", "E201", 2, -100,
                        CustomerType.NEW, 0, false
                )
        );
    }
}
