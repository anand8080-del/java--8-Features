package java_codes.StremAPIOperations;
                             //EXAMPLE OF BINARY OPERATOR & BIFUNCTION
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;

class A23 implements BiFunction<String,String[],Integer>
{
	public Integer apply(String s, String[] j)
	{
		return s.length()+j.length;
		
	}
}

class A24 implements BinaryOperator<Integer>
{
	public Integer apply(Integer i1,Integer i2)
	{
		return i1+i2;
	}
}

public class TTR8 {

	public static void main(String[] args) {
		
		A23 an = new A23();
		System.out.println(an.apply("Anand", new String[] {"an","bn","cn"}));
		
		System.out.println("***********************************************************");
		
		//with the help of lamda
		
		BiFunction<String,String[],Integer> b1 = ((i,j)->{return i.length()+j.length;});
		Integer res=b1.apply("anand", new String[] {"yee","haa","jaa"});
		System.out.println(res);
		
		Function<Integer,Integer> b2 = ((j) -> {return j+22;});
		Integer as=b2.apply( 22);
		System.out.println(as);
		
		BiFunction<String,String[],Integer> b3 = b1.andThen(b2);
		
		System.out.println(b3.apply("Aanan", new String[] {"kjscb"}));
		
		System.out.println("****************************************************");
		A24 an1 = new A24();
		System.out.println(an1.apply(100, 200));
		
		System.out.println("**************************************************");
		
		 BinaryOperator<Integer> B1 = BinaryOperator.maxBy((i,j) -> {return Integer.compare(i, j);});
		 System.out.println(B1.apply(100, 200));
		 
		 System.out.println("*****************************************************");

		 BinaryOperator<Double> B2 = BinaryOperator.maxBy((i,j) -> {return Double.compare(i, j);});
		 System.out.println(B2.apply(200.20,300.5552 ));
	}

}
