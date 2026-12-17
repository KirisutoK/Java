package Worker;

// Creation Date: December 17, 2026. at 2:05 PM
// Last Modified: December 17, 2026. at  3:01 PM

public class Salaried implements Employee {
    //=======VARIABLES=======//
    String name;
    double salary;

    //=======CONSTRUCTOR=======// NOTE: IN ORDER TO USE THIS FILES WE NEED A CONSTRUCTOR TO CREATE INSTANCES FROM OTHER FILES
    public Salaried(String name, double salary) {
        this.salary = salary;
        this.name = name;
    }


    //==========GETTERS==========\\ NOTE: TO ACCESS THE PRIVATE VARIABLES AND USE IT TO OTHER FILES
    @Override public double getGrossPay() {
        return salary;
    }
    @Override public String getName() {
        return name;
    }

    //==========SETTERS==========\\ NOTE: CHANGES THE VARIABLES ON THIS FILE

    //===========METHODS===========\\ NOTE: THIS ARE THE SPECIFIC PROCESS IN ORDER TO MEET THE DESIRED RESULTS

    // ================================================== OTHER CLASSES ================================================== \\
}
