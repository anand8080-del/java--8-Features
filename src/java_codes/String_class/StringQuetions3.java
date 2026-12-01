package java_codes.String_class;

public class StringQuetions3 {

	public static void main(String[] args) {
		String letters = "anand arjun";
		//String letters convert into upper or lower case first
		int count =0;
		letters.toLowerCase();
		char[] chars = letters.toCharArray();
		
		for(int i=0;i<letters.length();i++)
		{
			char ch= letters.charAt(i);
			for(int j=i;j<letters.length();j++)
			{
				if(chars[i]==chars[j])
				{
					count++;
					//System.out.println(chars[i]+ "count"+ count);
					
				}
				
			}
			System.out.println(chars[i]+ "count"+ count);
		}
	}
}
		
		
		


	


