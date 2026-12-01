package streamapi;  //Constructor Refferance

import java.util.List;

public class A3StreamApiOperation91 {

	public static void main(String[] args) {
		
		List<String > list = List.of("anand","anuradha");
		
		list.stream()
		.map(StringBuffer::new)
		.map(StringBuffer::reverse)
		.map(StringBuffer::toString)
		.forEach(System.out::println);

	}

}
