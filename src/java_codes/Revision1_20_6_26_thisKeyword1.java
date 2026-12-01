package java_codes;

//call one method into another method in current class using this keyword

class Test {
	
	public void display()
	{
		System.out.println("Display");
	}
	
	public void show()
	{
		this.display();
		System.out.println("Happy Bithday Arati Jagtap ");
	}
}

public class Revision1_20_6_26_thisKeyword1 {

	public static void main(String[] args) {
		
		Test test = new Test();
		
		test.show();

	}

}
