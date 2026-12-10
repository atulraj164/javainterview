package casting;

public class Dog extends Animal{
    public void bark(Integer a) {
    	a=a+4;
    	System.out.println("Dog bark  " + a);
    }
}
