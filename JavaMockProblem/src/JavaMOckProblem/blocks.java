package JavaMOckProblem;

public class blocks {
int a;
	public  blocks() {
		System.out.println("block constructor");
	}
	static {
		System.out.println("static block executed");
	}
	
	{
		System.out.println("instance block executed  "+a);
	}
	
	public blocks(int a) {
		this.a=a;
	}
}
