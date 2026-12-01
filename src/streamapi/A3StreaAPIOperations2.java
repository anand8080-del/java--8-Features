package streamapi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class A3StreaAPIOperations2 {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<>(Arrays.asList("anand","appa","sama","tuka"));
		
		list.stream()
		.filter((i) -> {return i.length()>=2;})
		.map((i) -> {return new StringBuffer(i).reverse().toString();})
		.forEach((s) -> {System.out.println("list reversed with the hwlp of an map "+s);});
	}

}
