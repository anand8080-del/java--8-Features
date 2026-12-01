package java_codes.StremAPIOperations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Example2 {

	public static void main(String[] args) {
		String xx = "welcoommee";
		char[] result =xx.toCharArray();
		
		//IntStream
		
		ArrayList<Character> an1 = new ArrayList<>();
		
		for(char i : result)
		{
			if(!an1.contains(i))
			{
				an1.add(i);
			}
		}
		
          System.out.println(an1);
	}

}
