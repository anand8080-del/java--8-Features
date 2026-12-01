package java_codes.jfc;

import java.util.ArrayList;
import java.util.List;

public class ListEX2 {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>();  
		
		list.add("Anand");
		list.add(1, null);
		list.addLast("INDIA");
		System.out.println(list.reversed());

	}

}
