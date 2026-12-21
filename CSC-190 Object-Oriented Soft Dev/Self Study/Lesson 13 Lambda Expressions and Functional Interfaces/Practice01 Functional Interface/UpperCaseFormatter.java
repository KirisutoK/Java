// Creation Date: December 21, 2026. at 5:36 PM
// Last Modified: December 21, 2026. at  5:41 PM

public class UpperCaseFormatter implements TextFormatter {
    //=======VARIABLES=======//

    //=======CONSTRUCTOR=======// NOTE: IN ORDER TO USE THIS FILES WE NEED A CONSTRUCTOR TO CREATE INSTANCES FROM OTHER FILES

    //==========GETTERS==========\\ NOTE: TO ACCESS THE PRIVATE VARIABLES AND USE IT TO OTHER FILES
    @Override public String format(String text) {
        return text.toUpperCase();
    }
    @Override public String formatTwice(String text) {
        return TextFormatter.super.formatTwice(text);
    }

    //==========SETTERS==========\\ NOTE: CHANGES THE VARIABLES ON THIS FILE

    //===========METHODS===========\\ NOTE: THIS ARE THE SPECIFIC PROCESS IN ORDER TO MEET THE DESIRED RESULTS


    // ================================================== OTHER CLASSES ================================================== \\
}
