package java_codes.jfc;

import java.util.ArrayList;
import java.util.Arrays;

public class Revision5_9_7_26_ListArray3 {

	public static void main(String[] args) {
		// calculate the Even numbersS
		ArrayList<Integer> Arr =new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9));
		
		for(int i=0;i<Arr.size();i++)
		{
			if(Arr.get(i)%2 != 0)
			{
				Arr.remove(i);
			}
		}
		
		
		System.out.println(Arr);

	}

}
