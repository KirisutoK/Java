// Creation Date: December 11, 2026. at 6:09 PM
// Last Modified: December 11, 2026. at  6:45 PM


public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        // ===OBJECTS=== \\
        FixedSquare FQ01 = new FixedSquare(5);
        FixedShape FR01 = new FixedShape(6, 7);
        Shape[] Shapes = {FQ01, FR01};

        stretch(FR01);
        // stretch(new FixedSquare(2)); // java: incompatible types: FixedSquare cannot be converted to FixedShape || NOTE: this is because the method only accepts FixedShape class
        System.out.println("Square: "+FQ01.getArea());

        printAllShapesArea(Shapes);
    }

    // =========================== METHODS =========================== \\

    public static void stretch(FixedShape r) {
        r.setWidth(5);
        r.setHeight(4);
        System.out.println("Rectangle after stretch: "+r.getArea());
    }

    public static void printAllShapesArea(Shape[] rectangles) {
        System.out.println("All Shapes:");
        for (Shape i: rectangles) {
            System.out.println(i.getArea());
        }
    }
}
