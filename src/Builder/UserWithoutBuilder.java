package Builder;

public class UserWithoutBuilder {
	private String firstName; // required
	private String lastName; // required
	private int age; // optional
	private String phone; // optional
	private String address; // optional

	public UserWithoutBuilder(String firstName, String lastName) {
		this(firstName, lastName, 0);
	}

	public UserWithoutBuilder(String firstName, String lastName, int age) {
		this(firstName, lastName, age, "");
	}

	public UserWithoutBuilder(String firstName, String lastName, int age, String phone) {
		this(firstName, lastName, age, phone, "");
	}

	public UserWithoutBuilder(String firstName, String lastName, int age, String phone, String address) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
		this.phone = phone;
		this.address = address;
	}
	// Getters...
}
