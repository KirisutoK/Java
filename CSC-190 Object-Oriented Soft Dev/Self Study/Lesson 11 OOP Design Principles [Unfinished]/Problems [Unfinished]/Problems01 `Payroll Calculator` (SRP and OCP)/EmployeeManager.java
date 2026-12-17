// Creation Date: December 17, 2026. at 2:58 PM
// Last Modified: December 17, 2026. at  3:01 PM

import Worker.Employee;

public class EmployeeManager {
    //=======VARIABLES=======//

    //=======CONSTRUCTOR=======// NOTE: IN ORDER TO USE THIS FILES WE NEED A CONSTRUCTOR TO CREATE INSTANCES FROM OTHER FILES

    //==========GETTERS==========\\ NOTE: TO ACCESS THE PRIVATE VARIABLES AND USE IT TO OTHER FILES
    public static void printAllEmployees(Employee[] employees) {
        for (Employee e: employees) {
            System.out.println(e.getName()+" | "+e.getClass().getSimpleName()+" | "+e.getGrossPay());
        }
    }

    //==========SETTERS==========\\ NOTE: CHANGES THE VARIABLES ON THIS FILE

    //===========METHODS===========\\ NOTE: THIS ARE THE SPECIFIC PROCESS IN ORDER TO MEET THE DESIRED RESULTS


    // ================================================== OTHER CLASSES ================================================== \\
}
