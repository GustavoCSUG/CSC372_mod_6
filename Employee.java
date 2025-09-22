package java7;

import java.util.Comparator;

public class Employee {
	private String id;
	private String name;
	private String address;
	
	public Employee(String id, String name, String address) {
		this.id = id;
		this.name = name;
		this.address = address;
	}
	
	public String getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public String getAddress() {
		return address;
	}
	
	@Override 
	public String toString() {
		return "employee{id= " + id + "name" + name ;
	}
	
	public static class EmployeeIdComparator implements Comparator<Employee> {
		@Override 
		public int compare(Employee emp1, Employee emp2) {
			return emp1.getId().compareTo(emp2.getId());
		}

	}
	public static class EmployeeNameComparator implements Comparator<Employee> {
		@Override 
		public int compare(Employee emp1, Employee emp2) {
			return emp2.getName().compareTo(emp1.getName());
		}

	}
	
}
