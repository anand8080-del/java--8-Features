package java_codes.InterfaceFunctional;

import java.util.function.Supplier;

public class Supplier2 {

	public static void main(String[] args) {
		
		// GENERATE THE 6 DIGIT OTP WITH THE HELP OF an SUPPLIER
		
//		Supplier<String> Str = () -> {
//			
//			int OTP = (int) (Math.random()*600000+4000); 
//			return String.valueOf(OTP);
//		};
//		
//		System.out.println(Str.get());
		
		// Generate AutoPassword
		
		String Char = "ABDJJSIKDYEFHFJDMNSHUIEFBJCEFDKDSsjhdcguguydfbj#@%!#%!%$!^$#bjmefugyfds";
		
		Supplier<String> Strr = () -> {
			
			StringBuilder xx = new StringBuilder();
			
			for(int i=0;i<5;i++)
			{
				int Index = (int) (Math.random()*Char.length());
				xx.append(Char.charAt(Index));
				
				
				
			}
			
			return xx.toString();
			
			
			
		};
		
		System.out.println(Strr.get());

	}

}
