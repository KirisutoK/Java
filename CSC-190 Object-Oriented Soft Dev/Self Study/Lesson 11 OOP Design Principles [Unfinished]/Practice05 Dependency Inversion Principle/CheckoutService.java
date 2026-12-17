// Creation Date: December 16, 2026. at 11:19 PM
// Last Modified: December 16, 2026. at 11:29 PM

import Interfaces.PaymentGateway;

public class CheckoutService {
    // private Gateways.PayPalGateway gateway = new Gateways.PayPalGateway();   // locked in
    public void checkout(PaymentGateway PG, double amount) {
        if (PG.charge(amount)) {
            System.out.println("Order complete");
        } else {
            System.out.println("Payment failed");
        }
    }
}
