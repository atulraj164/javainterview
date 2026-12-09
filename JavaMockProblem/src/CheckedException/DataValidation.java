package CheckedException;

public class DataValidation {
   
	public void CheckData(int[] arr) throws NoDataFoundException{
		
		if(arr==null) {
			throw new NoDataFoundException("No such data exists");
		}
		else {
			return ;
		}
	}
}
