package CheckedException;

public class Execution {
 
	public static void main(String[] args) {
		int arr[]=null;
		DataValidation d=new DataValidation();
		try {
		d.CheckData(arr);
	 }catch(NoDataFoundException e) {
	 System.out.println(e.getMessage());
	 e.printStackTrace();
	}
  }
}
