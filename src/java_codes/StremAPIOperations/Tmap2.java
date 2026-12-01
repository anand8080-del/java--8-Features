package java_codes.StremAPIOperations;

import java.util.Arrays;
import java.util.List;

public class Tmap2 {

	public static void main(String[] args) {
		
		
		 List<String> anan = Arrays.asList("anand","Anuuu","maharashtra","temples" ,"god");
	      anan.stream().map((i) -> { return i.toLowerCase();})
	      .map((k) -> {return new StringBuffer(k).append("   these all are indians").toString();})
	      .filter((n) -> {return n.startsWith("a");})
	      .forEach((t) -> {System.out.println(t + "   heyy its name start withs A");});
	      

	}

}
