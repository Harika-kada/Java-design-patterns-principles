package SingleResponsibilityPrinciple;

public class EmailService {
	public static void sendEmail(String to, String subject, String body) {
		System.out.println("Sending email to " + to);
		System.out.println("Subject: " + subject);
		System.out.println("Body:\n" + body);
	}
}
