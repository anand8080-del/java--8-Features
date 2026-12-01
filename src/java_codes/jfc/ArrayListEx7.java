package java_codes.jfc;

import java.util.ArrayList;
import java.util.Arrays;     
                             //calculate the even numbers in Arraylist

public class ArrayListEx7 {

    public static void main(String[] args) {

        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));

        for(int i=0; i<list1.size();i++)
        {
        	if(list1.get(i) % 2 !=0)
        	{
        		list1.remove(i);
        	}
        }
        
        System.out.println(list1);
    }
}
