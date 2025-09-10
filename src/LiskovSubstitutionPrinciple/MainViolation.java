package LiskovSubstitutionPrinciple;

public class MainViolation {
	public static void main(String[] args) {
		RectangleViolation rectangle = new RectangleViolation();
		
		rectangle.setWidth(5);
		rectangle.setHeight(10);
		
		System.out.println("Rectangle area: " + rectangle.calculateArea()); // 50
		
		// Using Square where Rectangle is expected
		RectangleViolation squareAsRectangle = new SquareViolation();
		
		squareAsRectangle.setWidth(5);
		squareAsRectangle.setHeight(10); // Unexpected behavior - both width and height become 10
		
		System.out.println("Square as rectangle area: " + squareAsRectangle.calculateArea()); // 100 (not expected)
		// This violates LSP because Square changes the behavior of Rectangle's methods
	}
}
