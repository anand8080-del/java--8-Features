package java_codes.jfc;

interface Deme<R, T , A>
{
	R ANiii(T t1 , T t2 , A a1);
}

class ANuuu implements Deme<String,Integer , String>
{
	public String ANiii(Integer t1 , Integer t2 , String a1 )
	{
		return t1 + t2 + a1;
	}
}


public class Generic$ {

	public static void main(String[] args) {
		
		Deme<String, Integer, String> obj = new ANuuu();
		System.out.println(obj.ANiii(100, 200, "Ananda"));
	}

}
