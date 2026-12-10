package casting;

public class Execution {
  public static void main(String[] args) {
	Animal animal=new Dog();
	//animal.eat();
	Integer a=5;
	Dog dog=(Dog) animal;
	
	dog.bark(a);
	
	System.out.println(a);
	//dog.eat();
}
}
