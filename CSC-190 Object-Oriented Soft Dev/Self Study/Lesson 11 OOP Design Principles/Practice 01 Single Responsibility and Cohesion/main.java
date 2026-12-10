// Creation Date: December 09, 2026. at 7:04 PM
// Last Modified: December 09, 2026. at  7:30 PM

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        StudentData SD = new StudentData("Alex", new double[]{92, 85, 78, 96});
        Display.printReport(SD);
        try {
            DataSaver.saveToFile("C:\\Users\\kiris\\OneDrive - Finger Lakes Community College\\Documents\\FLCC\\Coding\\Java\\CSC-190 Object-Oriented Soft Dev\\Self Study\\Lesson 11 OOP Design Principles\\Practice 01 Single Responsibility and Cohesion\\Sandbox", SD);
            System.out.println("Saved successfully!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // =========================== METHODS =========================== \\
}
