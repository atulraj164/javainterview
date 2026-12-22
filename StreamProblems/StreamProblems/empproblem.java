package StreamProblems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
    	   
    	   
    	   /**
    	    * 11. Sort employees by salary in ascending order.

12. Sort employees by salary in descending order.

13. Sort employees by name alphabetically.

14. Find the second-highest salary.

15. Find the second-highest-paid employee.

16. Find the top 3 highest-paid employees.

17. Find the average salary of employees.

18. Find employees whose salary is between 40,000 and 70,000.

19. Get a list of employee names sorted alphabetically.

20. Find the employee with the longest name.
    	    */
    	   
    	    employees.stream()
    	     .sorted(Comparator.comparingDouble((Employee e)->e.getSalary()).reversed())
    	     .skip(1).limit(1).forEach(e->System.out.println(e.getSalary()));
    	   
    	    employees.stream()
   	     .sorted(Comparator.comparingDouble((Employee e)->e.getSalary()).reversed())
   	     .skip(1).limit(1).forEach(e->System.out.println(e));
    	    
    	    
    	    employees.stream()
   	     .sorted(Comparator.comparingDouble((Employee e)->e.getSalary()).reversed())
   	     .limit(3).toList();
        	  
    	   double avg= employees.stream()
    	    .collect(Collectors.averagingDouble((Employee e)->e.getSalary()));
    	    
    	   System.out.println(avg);
    	   
    	   
    	   employees.stream()
    	   .filter(e-> e.getSalary()>40000 && e.getSalary()<70000)
    	   .forEach(e->System.out.println(e.getSalary()));
    	   
    	   employees.stream()
    	   .sorted(Comparator.comparing((Employee e)->e.getName()))
    	   .toList();
    	  
    	   
    	   /***
    	    * <a>21. Group employees by department.

22. Count employees in each department.

23. Find the average salary of each department.

24. Find the highest-paid employee in each department.

25. Find the lowest-paid employee in each department.

26. Find the total salary expenditure of each department.

27. Partition employees into two groups: salary greater than 50,000 and salary less than or equal to 50,000.

28. Find the second-highest salary in each department.

29. Create a Map where the key is employee name and the value is salary.

30. Join all employee names into a single comma-separated String.
    	    */
    	  Map<String,List<Employee>> groups=
    			  employees.stream()
    	           .collect(Collectors.groupingBy(e->e.getDepartment()));
    	       
    	 Map<>
    			   
    	   
	}
}
