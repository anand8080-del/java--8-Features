package java_codes.oops1;

class Tree
{
	public Tree()
	{
		
		System.out.println("its veryy imp for the green environment ");
		System.out.println("some trres gives more oxygen");
	}
	
}

class MangoTree extends Tree
{
	public MangoTree(String info)
	{
		super();
		System.out.println("mango used for the eating ");
	}
}

public class SuperExample {

	public static void main(String[] args) {
		MangoTree xx = new MangoTree("jwdbhw");

	}

}
