package InterfaceSegregationPrinciple;

public class DeviceMain {

	public static void usePrinter(Printer printer) {
		printer.print();
	}

	public static void useScanner(Scanner scanner) {
		scanner.scan();
	}

	public static void main(String[] args) {
		BasicPrinter basic = new BasicPrinter();
		usePrinter(basic);
		HighEndPrinter advanced = new HighEndPrinter();
		usePrinter(advanced);
		useScanner(advanced);
		MidRangePrinter mid = new MidRangePrinter();
		usePrinter(mid);
		useScanner(mid);
	}

}
