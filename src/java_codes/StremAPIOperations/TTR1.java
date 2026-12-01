package java_codes.StremAPIOperations;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

class Anand implements Predicate<String>
{
	public boolean test(String t)
	{
		return t.length()>5;
	}
}

class Anand2 implements Function<String, Integer>
{
	public Integer apply(String t)
	{
		return t.length();
	}
}
// TERMINAL OPERATION ALWAYS AT THE END WRITE
class Anand1 implements Consumer<Integer>
{
	public void accept(Integer s)
	{
		System.out.println("Grater than five length names is : "+s);
	}
}
public class TTR1 {

	public static void main(String[] args) {
		
		Anand an = new Anand();
		Anand2 an2 = new Anand2();
		Anand1 an1 = new Anand1();
		List<String> s1 = List.of("Ananda","Anuradha","Maharashtra","heyy");
		
		s1.stream()
		.filter(an)
		.map(an2)
		.forEach(an1);
		
		
		System.out.println("************************************************");
		
		s1.stream()
		.filter((i) -> {return i.length()>4;})
		.forEach((i) -> {System.out.println("Grater than five length names is : "+i);});
	}

}
