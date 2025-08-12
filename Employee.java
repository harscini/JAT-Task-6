package task6;


public class Employee {
	int id;
	String firstName;
	String lastName;
	int salary;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", salary=" + salary
				+ "]";
	}
	public int raiseSalary(int percent) {
		int increament = (this.salary*percent/100);
		this.salary = this.salary + increament;
		return this.salary;
	}
	public int getAnnualSalary() {
		return this.salary*12;
	}

	public static void main(String[] args) {
		Employee suresh = new Employee();
		suresh.setId(1);
		suresh.setFirstName("suresh");
		suresh.setLastName("s");
		suresh.setSalary(100);
		
		System.out.println(suresh);
		System.out.println(suresh.getAnnualSalary());
		suresh.raiseSalary(10);
		System.out.println("after increment");
		System.out.println(suresh);
		
	}
}
