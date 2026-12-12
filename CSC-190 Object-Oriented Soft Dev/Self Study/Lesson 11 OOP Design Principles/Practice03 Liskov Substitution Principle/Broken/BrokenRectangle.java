package Broken;

// Creation Date: December 11, 2026. at 6:12 PM
// Last Modified: December 11, 2026. at  6:41 PM

// NOTES: MADE BY CLAUDE

public class BrokenRectangle {
    protected double width;
    protected double height;

    public BrokenRectangle(double width, double height) {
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
