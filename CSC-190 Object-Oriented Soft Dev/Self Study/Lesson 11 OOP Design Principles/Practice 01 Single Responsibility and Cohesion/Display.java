// Creation Date: December 09, 2026. at 7:11 PM
// Last Modified: December 09, 2026. at  7:26 PM

// Responsiblity: Shows visuals based on input, printing or displaying information of a specific data
public class Display {
    //=======VARIABLES=======//

    //=======CONSTRUCTOR=======// NOTE: IN ORDER TO USE THIS FILES WE NEED A CONSTRUCTOR TO CREATE INSTANCES FROM OTHER FILES

    //==========GETTERS==========\\ NOTE: TO ACCESS THE PRIVATE VARIABLES AND USE IT TO OTHER FILES

    //==========SETTERS==========\\ NOTE: CHANGES THE VARIABLES ON THIS FILE

    //===========METHODS===========\\ NOTE: THIS ARE THE SPECIFIC PROCESS IN ORDER TO MEET THE DESIRED RESULTS

    public static void printReport(StudentData SD) {
        System.out.println("Student: " + SD.getName());
        System.out.println("Average: " + GradeCalculator.getAverage(SD.getGrades()));
        System.out.println("Grade: " + GradeCalculator.getLetterGrade(SD.getGrades()));
    }

    // ================================================== OTHER CLASSES ================================================== \\
}
