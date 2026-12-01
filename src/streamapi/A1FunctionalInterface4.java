package streamapi;  // generate 8 didgit AutoPassword //

import java.util.function.Supplier;

public class A1FunctionalInterface4 {

	public static void main(String[] args) {
		
		String letters = "abcdefghijklmnopqstuvwxyz@!#%$^&&*^**()*()-+/*";
		
		Supplier<String> sup = () -> {
			
			StringBuffer sb = new StringBuffer();
			
			for(int i=0; i<8;i++)
			{
			     int Index = (int) (Math.random()*letters.length());   	
			     
			     sb.append(letters.charAt(Index));
			}
			
			return sb.toString();
		};
				
             System.out.println(sup.get());
	}

}
