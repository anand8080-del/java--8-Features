package java_codes.oops5;

class Birds
{
	public Object m1()
	{
		System.out.println("heyyy its flying ");
		return null;
	}
}

class Birds1 extends Birds
{
	public String m1()
	{
		System.out.println("heyyyy its covarient Return type ");
		return "hii";
		
	}
}

class Birds2 extends Birds 
{
	public Integer m1()
	{
		System.out.println("covarient return type..........");
		return 11;
	}
}

class Birds3 extends Birds
{
	public Short m1()
	{
		System.out.println("Shorts also a child class of an object");
		return  1121;
	}
}

public class RuntimeEx2 {

	public static void main(String[] args) {
		
		Birds obj = new Birds1();
		obj.m1();
		
		Birds xx = new Birds2();
		xx.m1();
		
		Birds xy = new Birds3();
		xy.m1();
		
		

	}

}
