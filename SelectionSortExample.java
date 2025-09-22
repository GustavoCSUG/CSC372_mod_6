package java7;

import java.util.ArrayList;



public class SelectionSortExample {
	public static void main(String[] args) {
		ArrayList <Employee> employees = new ArrayList<>();	
		employees.add(new Employee("130", "charlie", "123  A Street"));
		employees.add(new Employee("104", "bob", "123 B Street"));
		employees.add(new Employee("111", "james", "123 C Street"));
		employees.add(new Employee("110", "sandy", "123 D Street"));
		employees.add(new Employee("105", "joe", "123 E Street"));
		employees.add(new Employee("106", "carl", "123 F Street"));
		employees.add(new Employee("108", "jimmy", "123 G Street"));
		employees.add(new Employee("109", "jesus", "123 H Street"));
		employees.add(new Employee("122", "ronald", "123 I Street"));
		employees.add(new Employee("120", "kim", "123 J Street"));
		
		System.out.println("Ordered ID numbers from smallest to largest:");
		
		SelectionSort.sort(employees, new Employee.EmployeeIdComparator());
		
		for (Employee emp : employees) {
			System.out.println("Employee ID:" + emp.getId());
		}
		
		System.out.println("Ordered names in descneding order:");
		SelectionSort.sort(employees, new Employee.EmployeeNameComparator());
		
		for (Employee emp : employees) {
			System.out.println(" Address: " + emp.getAddress() + " EmployeeName:" + emp.getName());
		}
	
	}

}
