package iuh.fit.khmt;
/**
 * @description: Rectangle - This is Hoang Huy's code
 * @author: Nguyen Hoang Huy
 * @version: 1.0
 * @created: 8/19/2025 6:49 PM
 */
public class Rectangle {
    private double length;
    private double width;

    /**
     * Default constructor
     */
    public Rectangle() {
        this.length = 1.0;
        this.width = 1.0;
    }
    /**
     * Constructor with parameters
     * @param length length of rectangle (must > 0)
     * @param width width of rectangle (must > 0)
     * @throws IllegalArgumentException if length or width <= 0
     */
    public Rectangle(double length, double width) {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Length and width must be greater than 0");
        }
        this.length = length;
        this.width = width;
    }
    /**
     * @return the length of rectangle
     */
    public double getlength() {
        return length;
    }
    /**
     * @return the width of rectangle
     */
    public double getwidth() {
        return width;
    }
    /**
     * Set new length
     * @param length must > 0
     * @throws IllegalArgumentException if length <= 0
     */
    public void setlength(double length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Length must be greater than 0");
        }
        this.length = length;
    }
    /**
     * Set new width
     * @param width must > 0
     * @throws IllegalArgumentException if width <= 0
     */
    public void setwidth(double width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be greater than 0");
        }
        this.width = width;
    }
    /**
     * @return area of rectangle
     */
    public double getArea() {
        return length * width;
    }
    /**
     * @return perimeter of rectangle
     */
    public double getPerimeter() {
        return 2 * (length + width);
    }
    @Override
    public String toString() {
        return "Rectangle[length=" + length + ", width=" + width + "]";
    }
}

