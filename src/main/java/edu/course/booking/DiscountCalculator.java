package edu.course.booking;

public class DiscountCalculator {

    public int calculateDiscount(CustomerType customerType,
                                 int totalOrdersInLastYear,
                                 boolean subscribedToNewsletter) {

        if (customerType == null) {
            throw new IllegalArgumentException("Customer type cannot be null");
        }

        if (totalOrdersInLastYear < 0) {
            throw new IllegalArgumentException("Order count cannot be negative");
        }

        if (customerType == CustomerType.NEW && totalOrdersInLastYear >= 10) {
            throw new IllegalArgumentException("NEW customer cannot have 10 or more orders");
        }

        int discount = 5;

        if (subscribedToNewsletter) {
            discount += 2;
        }

        switch (customerType) {
            case REGULAR:
                discount += 3;
                break;
            case PREMIUM:
                discount += 5;
                break;
            case NEW:
                break;
        }

        if (totalOrdersInLastYear >= 10) {
            discount += 5;
        }

        return Math.min(discount, 15);
    }
}