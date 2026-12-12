// Creation Date: December 11, 2026. at 6:25 PM
// Last Modified: December 11, 2026. at  6:47 PM

public class FixedSquare implements Shape {
    //=======VARIABLES=======//
    double sides;

    //=======CONSTRUCTOR=======// NOTE: IN ORDER TO USE THIS FILES WE NEED A CONSTRUCTOR TO CREATE INSTANCES FROM OTHER FILES
    public FixedSquare(double sides) {
        this.sides = sides;
    }

    //==========GETTERS==========\\ NOTE: TO ACCESS THE PRIVATE VARIABLES AND USE IT TO OTHER FILES
    public double getArea() {
        return sides * sides;
    }

    //==========SETTERS==========\\ NOTE: CHANGES THE VARIABLES ON THIS FILE
    public void setSides(double sides) {
        this.sides = sides;
    }

    //===========METHODS===========\\ NOTE: THIS ARE THE SPECIFIC PROCESS IN ORDER TO MEET THE DESIRED RESULTS


    // ================================================== OTHER CLASSES ================================================== \\
}
