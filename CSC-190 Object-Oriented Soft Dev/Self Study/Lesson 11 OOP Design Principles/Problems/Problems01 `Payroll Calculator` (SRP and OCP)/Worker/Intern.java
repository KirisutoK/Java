package Worker;

// Creation Date: December 17, 2026. at 2:35 PM
// Last Modified: December 17, 2026. at  3:01 PM

public class Intern implements Employee {
    //=======VARIABLES=======//
    String name;
    double stipend;

    //=======CONSTRUCTOR=======// NOTE: IN ORDER TO USE THIS FILES WE NEED A CONSTRUCTOR TO CREATE INSTANCES FROM OTHER FILES
    public Intern(String name, double stipend) {
        this.name = name;
        this.stipend = stipend;
    }

    //==========GETTERS==========\\ NOTE: TO ACCESS THE PRIVATE VARIABLES AND USE IT TO OTHER FILES
    @Override public String getName() {
        return name;
    }
    @Override public double getGrossPay() {
        return stipend;
    }

    //==========SETTERS==========\\ NOTE: CHANGES THE VARIABLES ON THIS FILE

    //===========METHODS===========\\ NOTE: THIS ARE THE SPECIFIC PROCESS IN ORDER TO MEET THE DESIRED RESULTS

    // ================================================== OTHER CLASSES ================================================== \\
}
