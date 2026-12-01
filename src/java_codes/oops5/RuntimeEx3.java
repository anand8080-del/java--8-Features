package java_codes.oops5;

class A
{
	
}


class Student
{
	public A m1()
	{
		
		return null;
		
	}
}

class Bench extends Student
{
	public A m1()
	{
		System.out.println("heyy its covarient datatypes");
		return null;
		
	}
}

public class RuntimeEx3 {

	public static void main(String[] args) {
		
		Student xx = new Bench();
		xx.m1();

	}

}
