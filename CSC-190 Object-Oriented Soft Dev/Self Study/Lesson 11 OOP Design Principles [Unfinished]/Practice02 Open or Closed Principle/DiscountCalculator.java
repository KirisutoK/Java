// Creation Date: December 11, 2026. at 5:56 PM
// Last Modified: December 11, 2026. at  5:59 PM

// NOTE: MADE BY CLAUDE

import Interfaces.Customer;

public class DiscountCalculator {
    public static double calculate(Customer customer, double price) {
        return price * customer.getDiscount();
    }
}
