package JavaMOckProblem;

public class MethodHiding {
	
      public static void main(String[] args) {
		 Person p=new Child();
		 
		 p.getDetail();
	//due to compile time binding in static methods
	}
}
