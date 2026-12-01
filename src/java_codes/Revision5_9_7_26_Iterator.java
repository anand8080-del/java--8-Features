package java_codes;  //Iterator //

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Revision5_9_7_26_Iterator {

	public static void main(String[] args) {
	
		List<String> Arr = new ArrayList<String>();
		
		Arr.add("Anand");    //hasnext true
		Arr.add("Samadhan");   // hasnext true
		Arr.add("Maharashtra");  //hasnext fallse its return boolean O/P 
		//if next Object Nothing Available then Hasnext Fallse 
		// next Traverse one by one Objects and prints it...
		
		Iterator<String> itr = Arr.iterator();
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
			
		}
		
		

	}

}
