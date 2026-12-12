package Printers;

// Creation Date: December 11, 2026. at 6:52 PM
// Last Modified: December 11, 2026. at  7:03 PM

import Interfaces.Faxable;
import Interfaces.Printable;
import Interfaces.Scannable;

public class AllInOnePrinter implements Faxable, Scannable, Printable {
    //=======VARIABLES=======//

    //=======CONSTRUCTOR=======// NOTE: IN ORDER TO USE THIS FILES WE NEED A CONSTRUCTOR TO CREATE INSTANCES FROM OTHER FILES

    //==========GETTERS==========\\ NOTE: TO ACCESS THE PRIVATE VARIABLES AND USE IT TO OTHER FILES

    //==========SETTERS==========\\ NOTE: CHANGES THE VARIABLES ON THIS FILE

    //===========METHODS===========\\ NOTE: THIS ARE THE SPECIFIC PROCESS IN ORDER TO MEET THE DESIRED RESULTS
    public void print(String document) { System.out.println("Printing: " + document); }
    public void scan(String document)  { System.out.println("Scanning: " + document); }
    public void fax(String document)   { System.out.println("Faxing: " + document); }


    // ================================================== OTHER CLASSES ================================================== \\
}
