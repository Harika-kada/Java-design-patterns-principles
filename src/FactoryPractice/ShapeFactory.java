package FactoryPractice;

public class ShapeFactory {
	// Factory Method: centralizes object creation
	public Shape create(String type) {
		switch (type.toLowerCase()) {
		case "circle":
			return new Circle();
		case "square":
			return new Square();
		case "rectangle":
			return new Rectangle();
		default:
			throw new IllegalArgumentException("Unknown shape: " + type);
		}
	}
}
