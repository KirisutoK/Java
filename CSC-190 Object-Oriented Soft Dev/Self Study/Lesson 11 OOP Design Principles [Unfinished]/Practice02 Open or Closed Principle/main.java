// Creation Date: December 11, 2026. at 5:47 PM
// Last Modified: December 11, 2026. at  6:01 PM

import Customers.*;

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        System.out.println("Regular:"+DiscountCalculator.calculate(new Regular(), 200.0));
        System.out.println("Student:"+DiscountCalculator.calculate(new Student(), 200.0));
        System.out.println("Senior:"+DiscountCalculator.calculate(new Senior(), 200.0));
        System.out.println("Military:"+DiscountCalculator.calculate(new Military(), 200.0));
        System.out.println("Employee:"+DiscountCalculator.calculate(new Employee(), 200.0));
    }

    // =========================== METHODS =========================== \\
}
