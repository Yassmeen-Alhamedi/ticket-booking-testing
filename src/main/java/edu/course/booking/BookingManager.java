
package edu.course.booking;

public class BookingManager {

    private final IEventRepository eventRepository;
    private final IPaymentGateway paymentGateway;
    private final INotificationService notificationService;
    private final DiscountCalculator discountCalculator;

    // Constructor Dependency Injection
    public BookingManager(
            IEventRepository eventRepository,
            IPaymentGateway paymentGateway,
            INotificationService notificationService,
            DiscountCalculator discountCalculator) {

        this.eventRepository = eventRepository;
        this.paymentGateway = paymentGateway;
        this.notificationService = notificationService;
        this.discountCalculator = discountCalculator;
    }

    public String bookTicket(BookingRequest request) {

        // 1. Validate basic booking information
        validateRequest(request);

        // 2. Calculate subtotal
        int subtotalInCents = calculateSubtotal(request);

        // 3. Calculate discount percentage
        int discountPercentage = discountCalculator.calculateDiscount(
                request.getCustomerType(),
                request.getTotalOrdersInLastYear(),
                request.isSubscribedToNewsletter()
        );

        // 4. Calculate discount amount
        int discountInCents = (int) (
                (long) subtotalInCents * discountPercentage / 100
        );

        // 5. Calculate final amount
        int finalAmountInCents = subtotalInCents - discountInCents;

        // 6. Check event availability
        boolean soldOut = eventRepository.isSoldOut(
                request.getEventId()
        );

        if (soldOut) {
            throw new EventSoldOutException(request.getEventId());
        }

        // 7. Process payment using final amount
        String transactionId = paymentGateway.processPayment(
                request.getCustomerId(),
                finalAmountInCents
        );

        if (transactionId == null || transactionId.isBlank()) {
            throw new IllegalStateException("Payment failed");
        }

        // 8. Create and save booking
        Booking booking = new Booking(
                request.getCustomerId(),
                request.getEventId(),
                request.getTicketQuantity(),
                finalAmountInCents,
                transactionId
        );

        eventRepository.saveBooking(booking);

        // 9. Send confirmation
        notificationService.sendConfirmation(
                request.getCustomerId()
        );

        return transactionId;
    }

    private void validateRequest(BookingRequest request) {

        if (request == null) {
            throw new IllegalArgumentException(
                    "Request cannot be null"
            );
        }

        if (request.getCustomerId() == null ||
                request.getCustomerId().isBlank()) {
            throw new IllegalArgumentException(
                    "Invalid customer ID"
            );
        }

        if (request.getEventId() == null ||
                request.getEventId().isBlank()) {
            throw new IllegalArgumentException(
                    "Invalid event ID"
            );
        }

        if (request.getTicketQuantity() < 1 ||
                request.getTicketQuantity() > 5) {
            throw new IllegalArgumentException(
                    "Invalid ticket quantity"
            );
        }

        if (request.getPricePerTicketInCents() <= 0) {
            throw new IllegalArgumentException(
                    "Invalid ticket price"
            );
        }
    }

    private int calculateSubtotal(BookingRequest request) {

        try {
            return Math.multiplyExact(
                    request.getTicketQuantity(),
                    request.getPricePerTicketInCents()
            );
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException(
                    "Subtotal is too large",
                    e
            );
        }
    }
}
