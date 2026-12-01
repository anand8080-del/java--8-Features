package java_codes.String_class;

public class String2SCP {

	public static void main(String[] args) {
		//1)
		String name= "Anand";
		String name2 = "Anand";
		System.out.println(name==name2);
		
		//both having same value anand they create only one copyy of anand inside the SCP
		// becouse unique literals only saved inside the SCP
		// it avoids the unique literals 
		// managed seperately by jvm optimization
		
		//2)
		String name3 = new String("anand");
		String name4 = new String("anand");
		
		// two differant objects are created
	    //that are stored inside the heap
		
		
		//3)
		String name5 = "ANand";
		String name6 = new String("ANand");
		
		// name5 stored inside the SCP
		//name6 stored inside the heap
		//using the .intern() method name6 give the refferance of SCP name5
		String anna = name5.intern();
		System.out.println(anna);
		
		
	}

}
