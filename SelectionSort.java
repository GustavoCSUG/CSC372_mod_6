package java7;

import java.util.ArrayList;
import java.util.Comparator;

public class SelectionSort {
	
	public static void sort(ArrayList<Employee> employees, Comparator<Employee> comparator) {
		int n = employees.size();
		
		for(int i = 0; i < n - 1; i++) {
			int min_index = i;
			for (int j = i + 1; j < n; j++) {
				if (comparator.compare(employees.get(j), employees.get(min_index)) < 0) {
					min_index = j;
		}
	}

		Employee temp = employees.get(min_index);
		employees.set(min_index, employees.get(i));
		employees.set(i, temp);
		
		}
	}
}
