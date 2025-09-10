package InterfaceSegregationPrinciple;

public class HighEndPrinterViolation implements MultiFunctionDeviceViolation {

	@Override
	public void print() {
		System.out.println("High quality printing");
	}

	@Override
	public void scan() {
		System.out.println("Scanning document");
	}

	@Override
	public void fax() {
		System.out.println("Sending fax");
	}

	@Override
	public void email() {
		System.out.println("Sending email");
	}

}
