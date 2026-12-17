package Worker;

// Creation Date: December 17, 2026. at 2:05 PM
// Last Modified: December 17, 2026. at  3:01 PM

public class Hourly implements Employee {
    //=======VARIABLES=======//
    String name;
    double rate;
    int hours;

    //=======CONSTRUCTOR=======// NOTE: IN ORDER TO USE THIS FILES WE NEED A CONSTRUCTOR TO CREATE INSTANCES FROM OTHER FILES
    public Hourly(String name, double rate, int hours) {
        this.rate = rate;
        this.hours = hours;
        this.name = name;
    }

    //==========GETTERS==========\\ NOTE: TO ACCESS THE PRIVATE VARIABLES AND USE IT TO OTHER FILES
    @Override public String getName() {
        return name;
    }
    @Override public double getGrossPay() {
        if (hours > 40) {
            double total = 0;
            int remainder = hours - 40;

            total += (rate * 40);
            total += ((1.5 * rate) * remainder);
            return total;
        }

        return rate * hours;
    }

    //==========SETTERS==========\\ NOTE: CHANGES THE VARIABLES ON THIS FILE

    //===========METHODS===========\\ NOTE: THIS ARE THE SPECIFIC PROCESS IN ORDER TO MEET THE DESIRED RESULTS


    // ================================================== OTHER CLASSES ================================================== \\
}
