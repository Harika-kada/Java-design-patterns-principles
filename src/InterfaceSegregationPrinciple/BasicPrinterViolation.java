package InterfaceSegregationPrinciple;

public class BasicPrinterViolation implements MultiFunctionDeviceViolation {

	@Override
	public void print() {
		System.out.println("Printing document");
	}

	@Override
	public void scan() {
		throw new UnsupportedOperationException("Scan not supported");
	}

	@Override
	public void fax() {
		throw new UnsupportedOperationException("Fax not supported");
	}

	@Override
	public void email() {
		throw new UnsupportedOperationException("Email not supported");
	}

}
