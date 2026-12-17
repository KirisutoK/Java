// Creation Date: December 17, 2026. at 2:03 PM
// Last Modified: December 17, 2026. at  3:01 PM

import Worker.*;

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        Salaried S01 = new Salaried("Maria", 4200.0);
        Hourly H01 = new Hourly("James", 20.0, 46);
        Commission C01 = new Commission("Priya", 8000.0);
        Intern I01 = new Intern("Leo", 1000.0);

        Employee[] employees = {S01, H01, C01, I01};
        EmployeeManager.printAllEmployees(employees);
        PaymentsCalculator P01 = new PaymentsCalculator(employees);
        P01.getTotalEmployeeGrossPays();

    }

    // =========================== METHODS =========================== \\
}
