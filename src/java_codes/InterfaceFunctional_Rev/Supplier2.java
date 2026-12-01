package java_codes.InterfaceFunctional_Rev;

public class Supplier2 {

	public static void main(String[] args) {
		
		String an="qwertyuiopasdfghjklzxcvbnm!@#$%^&*()";
		
		StringBuffer anand = new StringBuffer();
		
		
		for(int i=0;i<8;i++)
		{
			int result = (int) (Math.random()*an.length());
			
			 anand.append(an.charAt(result));
			
		}
		
		System.out.println("please use this Auto Password as a Password of your Account "+anand);
		
		

	}

}
