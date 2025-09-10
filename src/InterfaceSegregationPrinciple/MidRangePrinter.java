package InterfaceSegregationPrinciple;

public class MidRangePrinter implements Printer, Scanner {

	@Override
	public void print() {
		System.out.println("Standard quality printing");
	}

	@Override
	public void scan() {
		System.out.println("Scanning document");
	}

}
