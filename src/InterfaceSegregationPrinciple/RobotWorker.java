package InterfaceSegregationPrinciple;

public class RobotWorker implements Workable, Codable {
	@Override
	public void work() {
		System.out.println("Robot working");
	}

	@Override
	public void code() {
		System.out.println("Robot coding");
	}
}
