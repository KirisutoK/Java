package Gateways;// Creation Date: December 16, 2026. at 11:18 PM
// Last Modified: December 16, 2026. at 11:29 PM

// NOTES: THIS CODE IS FROM CLAUDE

import Interfaces.PaymentGateway;

public class PayPalGateway implements PaymentGateway {
    public boolean charge(double amount) {
        System.out.println("PayPal charged: $" + amount);
        return true;
    }
}
