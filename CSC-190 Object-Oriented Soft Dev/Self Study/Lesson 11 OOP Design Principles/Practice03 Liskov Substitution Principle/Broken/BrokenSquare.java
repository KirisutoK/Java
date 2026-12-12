package Broken;

// Creation Date: December 11, 2026. at 6:13 PM
// Last Modified: December 11, 2026. at  6:41 PM

// NOTES: MADE BY CLAUDE


public class BrokenSquare extends BrokenRectangle {
    public BrokenSquare(double side) {
        super(side, side);
    }

    @Override public void setWidth(double width) {
        this.width = width;
        this.height = width;   // a square must stay square
    }
    @Override public void setHeight(double height) {
        this.width = height;   // a square must stay square
        this.height = height;
    }
}
