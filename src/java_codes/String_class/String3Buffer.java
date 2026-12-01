package java_codes.String_class;

public class String3Buffer {
	
	
	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("hello");
		sb.append(" world");
		
		System.out.println(sb);
		
		sb.insert(6, " i am a java learner ");
		
		System.out.println(sb);
		
		
		sb.insert(5, " ananda");
		System.out.println(sb);
		
		sb.delete(5, 12);
		System.out.println(sb);
		
		sb.deleteCharAt(7);
		System.out.println(sb);
		
		sb.reverse();
		System.out.println(sb);
		
		sb.replace(0, 100, "my name is aarati arjun jagtap i am from bawada and just i completed my degree in i collage i ama currently in my final year of msc at sppu university");
		System.out.println(sb);
		
		
		sb.delete(0, 30);
		System.out.println(sb);
		
		// Constuctors in String buffer
		
		
		
		
		
		
		

	}

}
