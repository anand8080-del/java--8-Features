package streamapi;  //function<T,R> //


import java.util.function.Function;

public class A2FunctionalInterface3 {

	public static void main(String[] args) {
	
		Function<Integer, Integer> ss = (i) -> {
			
			return i*i;
		};
		
		System.out.println(ss.apply(5));
	}

}
