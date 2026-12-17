// Creation Date: December 11, 2026. at 6:23 PM
// Last Modified: December 11, 2026. at  6:47 PM

public class FixedShape implements Shape {
    double width;
    double height;

    public FixedShape(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }
}
