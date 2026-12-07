/**
 * Class.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * A rectangle object.
   */

  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates the area.
   */

  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the scale factor.
   */

  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether rectangle is larger than other.
   */

  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }

  }
}
