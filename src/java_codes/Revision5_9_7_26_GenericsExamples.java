package java_codes;

interface Adder<T>
{
	void add(T t1 , T t2);
}

class ADd<T> implements Adder<T>
{
	public void add(T t1 , T t2)
	{
		System.out.println(t1.equals(t2));
		
	}
}

public class Revision5_9_7_26_GenericsExamples {

	public static void main(String[] args) {
		
         Adder<String> add1 = new ADd<>();
         add1.add("Anand", "Anand");
         
         System.out.println("================Code Reusability==================");
         Adder<Integer> add2 = new ADd<>();
         add2.add(10, 10);
	}

}
