package java_codes.String_class;

public class StringQuetions2 {

	public static void main(String[] args) {
		//Q3) count the words in an a string
		//abcd=>127
        //@%$&=>256
		String str = "my name is anannd i am from bawada i am cuurently in my final year of electronics and telecommunications at sb patil collage of enginnering indapur";
		str.trim();
		// remove leading and triling whitespaces
		
		if(str.isEmpty())
		{
			System.out.println("the count of words  is: 0");
		}
		else 
		{
			String [] words = str.split(" ");
			int count_words = words.length;
			System.out.println("the count is: "+count_words);
			
		}
		
		//without the split method 
		
		String intro = "my name is anand i am from bawada i am a electronics Student ";
		intro.trim();
		boolean isword=false;
		int count=0;
		
		for(int i=0;i<intro.length();i++)
		{
			char ch = intro.charAt(i);
			System.out.println(ch);
			
			if(ch != ' ' && !isword)
			{
				isword=true;
				
			}
			 if(ch==' ')
			{
				count++;
			}
		}
		System.out.println("the count of words is: "+count);
		
		
	}

}
