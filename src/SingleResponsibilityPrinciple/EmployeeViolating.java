package SingleResponsibilityPrinciple;

public class EmployeeViolating {

	private String name;
	private String position;
	private double salary;

	// Constructor
	public EmployeeViolating(String name, String position, double salary) {
		this.name = name;
		this.position = position;
		this.salary = salary;
	}

	// Business logic methods
	public double calculateBonus() {
		return salary * 0.1; // 10% bonus
	}

	// Data persistence methods
	public void saveToDatabase() {
		// Code to save employee to database
		System.out.println("Saving " + name + " to database...");
	}

	// Report generation methods
	public void generatePerformanceReport() {
		// Code to generate performance report
		System.out.println("Generating performance report for " + name + "...");
	}

	// Getters and setters
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	// ... other getters and setters
}
