package java_codes.arrays;

public class Array4_Update_Call_by_Refferance {

	public static void update(int marks []) {
	    
		
	     for (int i=0;i<marks.length;i++) {     //10,20,30
	    
	    	 marks[i]=marks[i]+1;                //11,21,31
	     }
	}
	public static void main(String[] args) {
		
		
		int [] marks = {10,20,30,60,50,40};   
		update(marks);
		for (int i=0;i<marks.length;i++) {     //11,21,31
			
			System.out.println(marks[i]);
		}
		
	}
            
}
