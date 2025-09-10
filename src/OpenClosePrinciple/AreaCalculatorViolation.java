package OpenClosePrinciple;

public class AreaCalculatorViolation {

	public double calculateArea(Object shape) {
		if (shape instanceof CircleViolation) {
			CircleViolation circle = (CircleViolation) shape;
			return Math.PI * circle.getRadius() * circle.getRadius();
		} else if (shape instanceof RectangleViolation) {
			RectangleViolation rectangle = (RectangleViolation) shape;
			return rectangle.getWidth() * rectangle.getHeight();
		} else if (shape instanceof TriangleViolation) {
			TriangleViolation triangle = (TriangleViolation) shape;
			return 0.5 * triangle.getBase() * triangle.getHeight();
		}
		throw new IllegalArgumentException("Unknown shape type");
	}

}
