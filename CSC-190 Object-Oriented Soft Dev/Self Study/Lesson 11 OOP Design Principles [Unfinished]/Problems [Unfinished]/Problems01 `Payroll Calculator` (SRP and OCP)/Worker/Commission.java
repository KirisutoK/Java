package Worker;

// Creation Date: December 17, 2026. at 2:05 PM
// Last Modified: December 17, 2026. at  3:01 PM

public class Commission implements Employee {
    //=======VARIABLES=======//
    String name;
    double sales;

    //=======CONSTRUCTOR=======// NOTE: IN ORDER TO USE THIS FILES WE NEED A CONSTRUCTOR TO CREATE INSTANCES FROM OTHER FILES
    public Commission(String name, double sales) {
        this.name = name;
        this.sales = sales;
    }

    //==========GETTERS==========\\ NOTE: TO ACCESS THE PRIVATE VARIABLES AND USE IT TO OTHER FILES
    @Override public String getName() {
        return name;
    }
    @Override public double getGrossPay() {
        return 500 + (0.10 * sales);
    }

    //==========SETTERS==========\\ NOTE: CHANGES THE VARIABLES ON THIS FILE

    //===========METHODS===========\\ NOTE: THIS ARE THE SPECIFIC PROCESS IN ORDER TO MEET THE DESIRED RESULTS


    // ================================================== OTHER CLASSES ================================================== \\
}
