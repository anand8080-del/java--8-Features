package java_codes;
                   //Complete Example of ListIterator //

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Revision5_9_7_26_ListIterator1 {

	public static void main(String[] args) {
		
		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		
		
		ListIterator<Integer> litr = list.listIterator();
		
		while(litr.hasNext())
		{
			System.out.println("===============================================");
			System.out.println("next index....."+litr.nextIndex());
			Integer result = litr.next();
			System.out.println("traverse elements is......."+ result);
			System.out.println("privious index is...."+litr.previousIndex());
			
			

				
				
					
		}
		

	}

}
