package InterfaceSegregationPrinciple;

public class RobotWorkerViolation implements WorkerViolation {
	@Override
	public void work() {
		System.out.println("Robot working");
	}

	@Override
	public void eat() {
		throw new UnsupportedOperationException("Robots don't eat");
	}

	@Override
	public void sleep() {
		throw new UnsupportedOperationException("Robots don't sleep");
	}

	@Override
	public void attendMeeting() {
		throw new UnsupportedOperationException("Robots don't attend meetings");
	}

	@Override
	public void code() {
		System.out.println("Robot coding");
	}

	@Override
	public void design() {
		throw new UnsupportedOperationException("Robots don't design");
	}

}
