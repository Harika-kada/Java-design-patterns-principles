package InterfaceSegregationPrinciple;

public class WorkerMain {

	public static void makeHumanWork(HumanWorker human) {
		human.work();
		human.eat();
		human.sleep();
	}

	public static void makeRobotWork(RobotWorker robot) {
		robot.work();
		robot.code();
	}

	public static void main(String[] args) {
		HumanWorker human = new HumanWorker();
		makeHumanWork(human);
		RobotWorker robot = new RobotWorker();
		makeRobotWork(robot);
		// Now no class is forced to implement methods it doesn't need
	}

}
