package SerializationProblem;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import ComparatorProblem.Employe;

public class SerializeMain {
     public static void main(String[] args) {
	      Employee emp=new Employee(2,"rohan",24555);
	   
	      
	      try {
	    	  
	    	  FileOutputStream fos=new FileOutputStream("employe.txt");
	    	  ObjectOutputStream oos=new ObjectOutputStream(fos);
	    	  oos.writeObject(emp); 
	    	  oos.flush();
	    	  fos.close();
	    	  oos.close();
	    	  
	    	  
	      }catch(IOException e) {
	    	  e.printStackTrace();
	      }
         try {
	    	  FileInputStream fis=new FileInputStream("employe.txt");
        	  ObjectInputStream ois=new ObjectInputStream(fis);
        	  Employee e2= (Employee)ois.readObject();
        	  System.out.println(e2.getName()+"    "+e2.getSalary());
        	  fis.close();
        	  ois.close();
	    	
	      }catch(Exception e) {
	    	  
	      }
	      
	}
}
