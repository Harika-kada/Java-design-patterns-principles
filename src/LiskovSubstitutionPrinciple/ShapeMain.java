package LiskovSubstitutionPrinciple;

public class ShapeMain {

	public static void printArea(Shape shape) {

		System.out.println("Area: " + shape.calculateArea());
	}

	public static void main(String[] args) {
		Rectangle rectangle = new Rectangle(5, 10);
		printArea(rectangle);
		Square square = new Square(5);
		printArea(square);
		// Now we can't accidentally treat a Square as a Rectangle
		// Both implement Shape interface properly without behavior violations

	}

}
