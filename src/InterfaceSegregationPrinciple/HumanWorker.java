package InterfaceSegregationPrinciple;

public class HumanWorker implements Workable, Eatable, Sleepable, MeetingAttendable, Codable, Designable
{

	@Override
	public void work() {
		System.out.println("Human working");
	}

	@Override
	public void eat() {
		System.out.println("Human eating");
	}

	@Override
	public void sleep() {
		System.out.println("Human sleeping");
	}

	@Override
	public void attendMeeting() {
		System.out.println("Human attending meeting");
	}

	@Override
	public void code() {
		System.out.println("Human coding");
	}

	@Override
	public void design() {
		System.out.println("Human designing");
	}

}
