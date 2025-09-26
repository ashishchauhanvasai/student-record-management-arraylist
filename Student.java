package studentRecordManagementSystem;

public class Student {

	private int rollNumber;
	private String name;
	private int age;
	private double marks;

	//Getter && Setter Methods for the fields
	//it will help to set the private properties
	public int getRollNumber() {
		return rollNumber;
	}

	public void setRollNumber(int rollNumber) {
		this.rollNumber = rollNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public double getMarks() {
		return marks;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}

	//Constructors 
	public Student(int rollNumber, String name, int age, double marks) {
		super();
		this.rollNumber = rollNumber;
		this.name = name;
		this.age = age;
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "Student [rollNumber=" + rollNumber + ", name=" + name + ", age=" + age + ", marks=" + marks + "]";
	}
	
}
