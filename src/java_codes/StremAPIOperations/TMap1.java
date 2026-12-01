package java_codes.StremAPIOperations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;


public class TMap1 {

	public static void main(String[] args) {
		
//		List<String > names = new ArrayList<String>();
//		names.add("Anand");
//		names.add("Samadhan");
//		names.add("Appa");
//		
//		names.stream()
//		.map((t) -> {return t.toUpperCase();})
//		.forEach((i) -> {System.out.println(i);});
		
		List<String> abc = new ArrayList<String>();
		abc.add("Anand");
		abc.add("Samadhan");
		abc.add("maharashtra");
		
		Function<String , Integer> cde = (s) -> {return s.length();};
		Consumer<Integer> ss = (i) -> {System.out.println(i);};
		
		abc.stream()
		.map(cde)
		.forEach(ss);
		
		System.out.println("*****");
		
		
		List<String> gg = Arrays.asList("anand","anand","maharashtra");
		
		gg.stream()
		.map((s) -> {return s.length();})
		.forEach((i)-> {System.out.println(i);});
		
		System.out.println("************");
		
		
		
		List<String> jj = Arrays.asList("Anand","AQWE","MAharashtra");
		
		Function<String , String> hhh = (s) -> {return s.toUpperCase();};
		
		Function<String , StringBuffer> ddd = (r) -> {return new StringBuffer(r).reverse();};
		
		Consumer<StringBuffer> xx = (b) -> {System.out.println(b);};
		
		jj.stream()
		.map(hhh).map(ddd).forEach(xx);
		
		
		System.out.println("*********");
		
		
       List<String> j1 = Arrays.asList("Anand","AQUA","MAharashtra");
		
//		Function<String , String> hhh1 = (s) -> {return s.toUpperCase();};
//		
//		Function<String , String> ddd1 = (r) -> {return new StringBuffer(r).reverse().toString();};
//		
//		Consumer<String> xyyy = (b1) -> {System.out.println(b1);};
//		
//		j1.stream()
//		.map(hhh1).map(ddd1).forEach(xyyy);
//		
		
       
       j1.stream()
       .map((s) -> {return s.toLowerCase();}).map((b) -> {return new StringBuffer(b).reverse().toString();})
       .forEach((p) -> {System.out.println(p);});
       
       System.out.println("**********");
       
       j1.stream()
       .map((h) -> {return h+"Anand";})
       .map((v) -> {return v.length();})
       .forEach((l) -> {System.out.println(l);});
       
      
		
		
		
		
		
		
		
		
		

	}

}
