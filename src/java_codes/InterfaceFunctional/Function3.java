package java_codes.InterfaceFunctional;

import java.util.function.Function;

public class Function3 {

	public static void main(String[] args) {
		
		Function<String , Integer> Anan = (s) -> {
			
			return s.length(); 
		};
		
		//System.out.println(Anan.apply("this is the best way to achives your goal"));
		
		Function<Character[] ,String> Anan2 = (c) -> {
			
			String na = new String();
			
			for(char c1 : c)
			{
				
				na+=c1;
		    }
		    	    return na;	
		};
		
		
		Function<Character[] , Integer> Anan3 = Anan.compose(Anan2);
		
		System.out.println(Anan3.apply(new Character[] {'a','v','d','y'}));

}
}
