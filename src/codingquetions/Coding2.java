package codingquetions;

public class Coding2 {

	public static void main(String[] args) {
		
		//Checks String is Palindrome or not 
		
		String str="madam";
		
		String result="";
		
		for(int i=str.length()-1;i>=0;i--)
		{
			result=result+str.charAt(i);
		}
		
		if(str.equals(result))
		{
			System.out.println("the String is Palimdrome of name/ "+result);
		}
		else
		{
			System.out.println("the String is not a Palindrome "+result);
		}

	}

}
