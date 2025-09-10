package InterfaceSegregationPrinciple;

public class DeviceMainViolation {

	public static void main(String[] args) {

		MultiFunctionDeviceViolation basic = new BasicPrinterViolation();
		basic.print();
		basic.scan(); // Throws exception
		MultiFunctionDeviceViolation advanced = new HighEndPrinterViolation();
		advanced.print();
		advanced.scan();

	}

}
