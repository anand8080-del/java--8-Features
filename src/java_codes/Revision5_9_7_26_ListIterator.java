package java_codes;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Revision5_9_7_26_ListIterator {

	public static void main(String[] args) {
		
		List<String> l1 = new ArrayList<>();
		l1.add("java");             // index Start from Zero
		l1.add(1, "prasad");
		l1.add("python");
		l1.add("PHP");
		l1.addFirst("Anand");
		l1.add("maharashtra");
		
		ListIterator<String> litr = l1.listIterator();
		while(litr.hasNext())
		{
			System.out.println(litr.next());
		   
		}
		
		System.out.println("============================================");
		
		
		while(litr.hasPrevious())
		{
			System.out.println(litr.previous());
		}
		
		
	}

}
