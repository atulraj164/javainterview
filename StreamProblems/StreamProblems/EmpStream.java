package StreamProblems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmpStream {
     public static void main(String[] args) {
    	 List<Employee> employees = Arrays.asList(
    			    new Employee(1, "Rahul", "IT", 50000),
    			    new Employee(2, "Amit", "HR", 30000),
    			    new Employee(3, "Priya", "IT", 70000),
    			    new Employee(4, "Neha", "Finance", 40000),
    			    new Employee(5, "Vikas", "HR", 70000)
    			);
    	 
//Sort employees by salary (ascending)
   	     List<Employee> employees1= employees.stream()
   	     .sorted(Comparator.comparingDouble((Employee n)->n.getSalary()))
   	     .collect(Collectors.toList());
   	 
   
//Sort employees by salary (descending) 
    	  employees1= employees.stream()
    	  .sorted(Comparator.comparingDouble((Employee n)->n.getSalary()).reversed())
    	  .collect(Collectors.toList());
    	 
    	  
//Sort Employees by Name (Alphabetically)
    	  employees1= employees.stream()
    			  .sorted((Employee e,Employee f)-> e.getName().compareTo(f.getName()))
    			  .toList();
    	  
    	  //or
    	  employees1= employees.stream()
    			  .sorted(Comparator.comparing((Employee e)->e.getName()))
    			  .toList();
    	  
 //Sort Employees by Department
    	  
    	  employees1= employees.stream()
    			  .sorted(Comparator.comparing((Employee e)->e.getDepartment()))
    			  .collect(Collectors.toList());
    			  
    	  
//Problem 5 – Sort Employees by Multiple Fields
    	  
    	  employees1= employees.stream()
    			  .sorted(
    			   Comparator.comparing((Employee e)->e.getDepartment())
    			  .thenComparing(Comparator.comparingDouble((Employee e)->e.getSalary())
    			  .reversed())
    			   )
    			  .collect(Collectors.toList());
    	  
//Problem 6 - Sort by Salary, Then by Name    	  
    	  /*
    	   * 1. Sort employees by salary in descending order.
             2. If salaries are equal, sort employee names alphabetically in ascending order.
    	   */
    	  
    	  employees1=employees.stream()
    			  .sorted(
    				Comparator.comparingDouble((Employee e)->e.getSalary()).reversed()
    				.thenComparing(Comparator.comparing((Employee e)->e.getName()))
    			  )
    			  .collect(Collectors.toList());
    	  
//Problem 7 – Sort Employees by Name Length
    	  employees1=employees.stream()
    			  .sorted(
    				      Comparator.comparingInt((Employee e)->e.getName().length())
    				      .thenComparing(Comparator.comparing((Employee e)->e.getName()))
    					  )
    			  .collect(Collectors.toList());
    	  
//Problem 8 – Find the Top 3 Highest-Paid Employees
    	  employees1=employees.stream()
    			  .sorted(
    					  Comparator.comparingDouble((Employee e)->e.getSalary()).reversed()
    					  )
    			  .limit(3)
    			  .collect(Collectors.toList());
    	  
    	  
 //Problem 9 – Find the Second-Highest Distinct Salary Employee  	
    	  employees1=employees.stream()
    			  .sorted(
    					  Comparator.comparingDouble((Employee e)->e.getSalary()).reversed()
    					  )
    			  .skip(1)
    			  .limit(1)
    			  .collect(Collectors.toList());
    	  
    	  
    	 employees1.forEach(System.out::println);
    	 
  
    	 
	}
}
