package InterfaceSegregationPrinciple;

public class WorkerMainViolation {

	public static void main(String[] args) {
		WorkerViolation human = new HumanWorkerViolation();
		human.work();
		human.eat();
		WorkerViolation robot = new RobotWorkerViolation();
		robot.work();
		robot.eat(); // Throws UnsupportedOperationException
	}

}
