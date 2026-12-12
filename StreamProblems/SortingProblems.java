package StreamProblems;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SortingProblems {
     public static void main(String[] args) {
		List<Integer>list=new ArrayList<>(List.of(1,5,9,4,3,6));
		
		list.stream().sorted(Comparator.comparingInt(a->a)).forEach(System.out::println);
		list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);	
		list.stream().sorted((a,b)->a.compareTo(b)).forEach(System.out::println);
	    list.stream().sorted(Comparator.comparing(a->a)).forEach(System.out::println);
	    
	    //
	    
	    String s="rajababu";
	    s=s.chars().sorted().toString();
	    System.out.println(s.toString());
		
	}
}
