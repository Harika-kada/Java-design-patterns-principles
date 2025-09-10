package FactoryPractice;

public class FactoryMethodDemo {

	public static void main(String[] args) {
		ShapeFactory factory = new ShapeFactory();
		Shape s1 = factory.create("circle");
		Shape s2 = factory.create("square");
		Shape s3 = factory.create("rectangle");
		s1.draw();
		s2.draw();
		s3.draw();
	}

}
