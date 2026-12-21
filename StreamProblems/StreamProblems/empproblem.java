package StreamProblems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class empproblem {
    public static void main(String[] args) {
		/***
		 * 1. Find all employees whose salary is greater than 50,000.
2. Print the names of all employees.
3. Find employees working in the IT department.
4. Count the total number of employees.
5. Find employees whose age is greater than 25.
6. Find the employee with the highest salary.
7. Find the employee with the lowest salary.
8. Convert all employee names into uppercase.
9. Find employees whose names start with 'A'.
10. Calculate the total salary of all employees.
	*/
    	
    	
    	List<Employee> employees = Arrays.asList(
    		    new Employee(1, "Atul", "IT", 60000),
    		    new Employee(2, "Rahul", "HR", 40000),
    		    new Employee(3, "Amit", "IT", 75000),
    		    new Employee(4, "Neha", "Finance", 55000),
    		    new Employee(5, "Priya", "HR", 80000),
    		    new Employee(6, "Rohit", "IT", 450000),
    		    new Employee(7, "Sneha", "Finance", 90000),
    		    new Employee(8, "Karan", "IT", 65000)
    		);
    	
    	//1
    	   employees.stream().filter(e->e.getSalary()>50000)
    	    .forEach(System.out::
    	    	println);
    	   
    	   //2
    	   employees.stream().forEach(e->System.out.println(e.getName()));
    	   //3
    	   employees.stream().filter(e->e.getDepartment().equals("IT"))
    	   .forEach(System.out::println);
    	   
    	   //4
    	  System.out.println(employees.stream().count());
    	  
    	  //6
    	   System.out.println(employees.stream()
    			   .sorted(Comparator.comparingDouble(
    			  (Employee e)->e.getSalary())
    			  .reversed())
    			  .findFirst().get());
     //7
    	   System.out.println(employees.stream()
    			   .sorted(Comparator.comparingDouble((Employee e)->e.getSalary()))
    			  .findFirst().get());
    	//8
    	   employees.stream()
    	   .map(e->e.getName().toUpperCase());
    	   
    	   
	}
}
