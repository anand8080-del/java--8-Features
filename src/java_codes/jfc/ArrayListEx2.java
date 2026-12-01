package java_codes.jfc;
import java.util.*;
public class ArrayListEx2 {

	public static void main(String[] args) {
		
		ArrayList<Integer> obj = new ArrayList<>();
		
		    obj.add(null);                 // allowed, but be careful
	        obj.add(10);
	        obj.add(1, 12);               // insert at index 1
	        obj.add(100);                 // adds at last by default

		
		Iterator<Integer> inter = obj.iterator();
		while(inter.hasNext())
		{
			System.out.println(inter.next());
		}
		
		System.out.println();
		
		
		ListIterator<Integer> inter2 = obj.listIterator(obj.size());
		
		while(inter2.hasPrevious())
		{
			System.out.println(inter2.previous());
		}
		
		

	}

}
