// Creation Date: December 21, 2026. at 5:31 PM
// Last Modified: December 22, 2026. at 12:40 PM

@FunctionalInterface public interface TextFormatter { // A Template/Contract that gives requirements for a class
    //==========GETTERS==========\\ NOTE: TO ACCESS THE PRIVATE VARIABLES AND USE IT TO OTHER FILES
    default String formatTwice(String text) {
        return format(format(text));
    }
    // NOTE: this method is not abstract because it is defined `default`

    String format(String text);
    // String trim(String text);
    // NOTE: `@FunctionalInterface` must only have 1 abstract method

    //==========SETTERS==========\\ NOTE: CHANGES THE VARIABLES ON THIS FILE

    //===========METHODS===========\\ NOTE: THIS ARE THE SPECIFIC PROCESS IN ORDER TO MEET THE DESIRED RESULTS
}

// Methods and Interfaces are public by default
