package ComparatorProblem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Comparatormain {
	
 public static void main(String[] args) {
	 
	List<Employe>list=new ArrayList<>(List.of(new Employe(1,"harshit",23555),
			new Employe(2,"rohan",24555),
			new Employe(3,"abhiyuja",21555)
			));


  Collections.sort(list,new Comparator<Employe>() {
	 public int compare(Employe e1,Employe e2){
		  return Double.compare(e1.salary, e2.salary);
	  }
  });
  
  for(Employe emp:list) {
	  System.out.println(emp.salary);
  }
  
} 
}
