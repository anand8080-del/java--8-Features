package java_codes.String_class;

public class String1 {

	public static void main(String[] args) {
		//.equals() method
		String a = new String("abc");
		String b = new String("abc");
		System.out.println(a.equals(b));
		boolean anyy = a.equalsIgnoreCase(b);
		System.out.println(anyy);
		
		//.charAt() method
		String str = new String("anand");
		 char index= str.charAt(3);	
		System.out.println(index);
		
		//.toUpperCase() method
		String strr = new String("anuradha ");
		       strr= "maharashtra";
		String giveupper = strr.toUpperCase();
		System.out.println(giveupper);
		
		//.toLowerCase() method
		String anan = new String ("ANURADHA ANAND");
		String anand = anan.toLowerCase();
		System.out.println(anand);
		
		//.toCharArray() method
		String str1= new String("anandjagtap");
		char[] arr= str1.toCharArray();
		//System.out.println(arr);
////		for(char c : arr)
////		{
////		System.out.println(c);
//			
//		}
		System.out.println("***************************");
		for(int i=0; i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
		
		
		String str2= new String("ANURADHA");
		String str3= new String("anuradha");
		
		boolean anuu= str2.equalsIgnoreCase(str3);
		
		System.out.println(anuu);
		
		
		
		String an = new String("latur is a very good city");
		
		       char[] charArray = an.toCharArray();
		       int num=0;
		       
		       
		       for(int i=0;i<charArray.length;i++)
		       {
		    	   System.out.println(charArray[i]);
		    	   num++;
		    	   
		    	   
		       }
		       System.out.println(charArray.length);
		       System.out.println(num);
		       
		
		       
		       String strrrr = "  anandaa ";
		// whitespace also be included or measure in isempty case
		       
		       strrrr.isEmpty();
		       boolean 	city = strrrr.isEmpty();
		       System.out.println(city);
		       
		       
		       boolean isblank = strrrr.isBlank();
		       // it ignores whitespaces in isblank() method 
		       System.out.println(isblank);
		       
		      String s = new String(strrrr.concat("anuuuuu"));
		       System.out.println(s);
		       
		       //toEqualIgnoreCase() method 
		       String p ="maharashtra";
		       String n = "MAHARAshtra";
		     boolean xy = n.equalsIgnoreCase(p);
		     System.out.println(n.equalsIgnoreCase(p));
		     System.out.println(xy);
		     
		     //.isBlank() method 
		     String An = new String("");
		    System.out.println(An.isBlank());
		    
		    //.isEmpty() method
		    String AAn = new String("");
		    System.out.println(AAn.isEmpty());
		    
		    //.trim() method 
		    String hmm = "        anand arjun jagtap....    ";
		    String oyy = hmm.trim();
		    System.out.println(oyy);
		    
		    
		    //.subString(int start) method 
		    
		    String name2= " arjun jagtap";
		    String name3 = new String(name2.substring(3));
		    System.out.println(name3);
		    
		    //.subString(int start , int end-1); method
		    
		    String ananan= name2.substring(0, 6);
		    System.out.println(ananan);
		    
		    
		     
		     
		     
	}

}
