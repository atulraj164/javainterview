package StreamProblems;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortingProblems {
     public static void main(String[] args) {
		List<Integer>list=new ArrayList<>(List.of(1,5,9,4,3,6));
		
		list.stream().sorted(Comparator.comparingInt(a->a)).forEach(System.out::println);
		list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);	
		list.stream().sorted((a,b)->a.compareTo(b)).forEach(System.out::println);
	    list.stream().sorted(Comparator.comparing(a->a)).forEach(System.out::println);
	    
	    
	    //
	    
	   List<String>str=new ArrayList<>(List.of("atul","shanu","babuaa","shanu"));
	   str.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
	   str.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
	   str.stream().sorted(Comparator.comparingInt((String a)->a.length())).forEach(System.out::println);
	   str.stream().sorted(Comparator.comparingInt((String a)->a.length()).reversed()).forEach(System.out::println);
	   str.stream().distinct().sorted(Comparator.naturalOrder()).forEach(System.out::println);
	   
	   String s="bacde";
	   String k=s.chars().sorted().mapToObj(a->(char)a).map(a->String.valueOf(a)).collect(Collectors.joining());
	   System.out.println(k);
	  s.chars().mapToObj(c->(char)c)
	  .sorted(Comparator.reverseOrder())
	  .map(c->String.valueOf(c))
	  .collect(Collectors.joining());
	  
	  
	  
	  S
	  
	  
	}
}
