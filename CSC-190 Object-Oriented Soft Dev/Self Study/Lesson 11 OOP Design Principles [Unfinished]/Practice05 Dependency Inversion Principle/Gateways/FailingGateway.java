package Gateways;// Creation Date: December 16, 2026. at 11:18 PM
// Last Modified: December 16, 2026. at 11:32 PM

// NOTES: THIS CODE IS FROM CLAUDE

import Interfaces.PaymentGateway;

public class FailingGateway implements PaymentGateway {
    public boolean charge(double amount) {
        System.out.println("Declined: $" + amount);
        return false;
    }
}
