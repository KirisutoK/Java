// Creation Date: December 11, 2026. at 7:12 PM
// Last Modified: December 16, 2026. at 11:40 PM

import Gateways.CreditCardGateway;
import Gateways.FailingGateway;
import Gateways.PayPalGateway;

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        CheckoutService CheckOut = new CheckoutService();
        
        CheckOut.checkout(new PayPalGateway(), 49.99);
        CheckOut.checkout(new CreditCardGateway(), 120.0);
        CheckOut.checkout(new FailingGateway(), 15.5);
    }

    // =========================== METHODS =========================== \\
}
