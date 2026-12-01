package java_codes;

interface Summer<T , R>
{
	R sum(T t1 );
}

class Adder11<T,R> implements Summer<String , Integer>
{

	@Override
	public Integer sum(String t1) {
		
		return t1.length();
	}
	
}

public class Revision5_9_7_26_GenericsExamples2 {

	public static void main(String[] args) {
		
		Summer<String, Integer> std = new Adder11<String,Integer>();
		System.out.println(std.sum("Anand"));
		
	}

}
