// Creation Date: December 09, 2026. at 7:19 PM
// Last Modified: December 09, 2026. at  7:30 PM

import java.io.FileWriter;
import java.io.IOException;

// Responsibility: Saves the Data into a File
public class DataSaver {
    //=======VARIABLES=======//

    //=======CONSTRUCTOR=======// NOTE: IN ORDER TO USE THIS FILES WE NEED A CONSTRUCTOR TO CREATE INSTANCES FROM OTHER FILES

    //==========GETTERS==========\\ NOTE: TO ACCESS THE PRIVATE VARIABLES AND USE IT TO OTHER FILES

    //==========SETTERS==========\\ NOTE: CHANGES THE VARIABLES ON THIS FILE

    //===========METHODS===========\\ NOTE: THIS ARE THE SPECIFIC PROCESS IN ORDER TO MEET THE DESIRED RESULTS
    public static void saveToFile(String path, StudentData SD) throws IOException {
        try (FileWriter fw = new FileWriter(path)) {
            fw.write(SD.getName()+","+GradeCalculator.getAverage(SD.getGrades())+","+GradeCalculator.getLetterGrade(SD.getGrades()));
        }
    }

    // ================================================== OTHER CLASSES ================================================== \\
}
