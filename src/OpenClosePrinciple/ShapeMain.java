package OpenClosePrinciple;

public class ShapeMain {

	public static void main(String[] args) {
		Shape circle = new Circle(8);
		Shape rectangle = new Rectangle(9, 5);
		Shape triangle = new Triangle(2, 7);
		
		AreaCalculator calculator = new AreaCalculator();
		
		System.out.println("Circle area: " + calculator.calculateArea(circle));
		System.out.println("Rectangle area: " + calculator.calculateArea(rectangle));
		System.out.println("Triangle area: " + calculator.calculateArea(triangle));
	}

}
