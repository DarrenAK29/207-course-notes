/**
 * A rectangle with a width and a height.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Sets the width and height of a rectangle based on its params {@code w} and {@code h}.
     *
     * @param w a double representing width.
     * @param h a double representing height.
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Returns the area of this Rectangle.
     *
     * @return a double as the area calculated by width * height.
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle.
     *
     * @param factor a double representing how much to multiply each dimension by.
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Returns true or false depending on which rectangle is larger.
     *
     * @param other a Rectangle object to compare against.
     * @return {@code true} or {@code false},
     *         depending on whether this Rectangle is larger than the other.
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}
