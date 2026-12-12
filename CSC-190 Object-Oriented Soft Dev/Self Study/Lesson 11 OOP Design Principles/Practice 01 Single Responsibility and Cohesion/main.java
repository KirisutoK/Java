// Creation Date: December 09, 2026. at 7:04 PM
// Last Modified: December 09, 2026. at 11:32 PM

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        StudentData SD = new StudentData("Alex", new double[]{92, 85, 78, 96});
        Display.printReport(SD);
        try {
            DataSaver.saveToFile("Sandbox/Test.txt", SD);
            System.out.println("Saved successfully!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // =========================== METHODS =========================== \\
}
