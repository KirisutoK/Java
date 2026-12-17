package Interfaces;// Creation Date: December 16, 2026. at 11:17 PM
// Last Modified: December 16, 2026. at 11:29 PM

public interface PaymentGateway { // A Template/Contract that gives requirements for a class
    //==========GETTERS==========\\ NOTE: TO ACCESS THE PRIVATE VARIABLES AND USE IT TO OTHER FILES

    //==========SETTERS==========\\ NOTE: CHANGES THE VARIABLES ON THIS FILE

    //===========METHODS===========\\ NOTE: THIS ARE THE SPECIFIC PROCESS IN ORDER TO MEET THE DESIRED RESULTS
    boolean charge(double charge);
}

// Methods and Interfaces are public by default
