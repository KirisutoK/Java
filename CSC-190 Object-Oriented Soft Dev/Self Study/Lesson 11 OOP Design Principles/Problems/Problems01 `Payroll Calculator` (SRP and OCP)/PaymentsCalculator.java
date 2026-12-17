// Creation Date: December 17, 2026. at 2:18 PM
// Last Modified: December 17, 2026. at  3:01 PM

import Worker.Employee;

public class PaymentsCalculator {
    //=======VARIABLES=======//
    private Employee[] employees;

    //=======CONSTRUCTOR=======// NOTE: IN ORDER TO USE THIS FILES WE NEED A CONSTRUCTOR TO CREATE INSTANCES FROM OTHER FILES
    public PaymentsCalculator(Employee[] employees) {
        this.employees = employees;
    }

    //==========GETTERS==========\\ NOTE: TO ACCESS THE PRIVATE VARIABLES AND USE IT TO OTHER FILES

    //==========SETTERS==========\\ NOTE: CHANGES THE VARIABLES ON THIS FILE

    //===========METHODS===========\\ NOTE: THIS ARE THE SPECIFIC PROCESS IN ORDER TO MEET THE DESIRED RESULTS
    public void getTotalEmployeeGrossPays() {
        double total = 0;
        for (Employee e: employees) {
            total += e.getGrossPay();
        }
        System.out.println("Total: "+total);
    }




    // ================================================== OTHER CLASSES ================================================== \\
}
