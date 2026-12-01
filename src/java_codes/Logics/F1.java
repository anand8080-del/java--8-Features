package java_codes.Logics;
import java.util.Scanner;
public class F1 {

	public static void main(String[] args) {
		//Project1) student marks calculator
		int sum=0;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter subjects of student: ");
		int sub=sc.nextInt();
		
		int [] marks = new int[sub];
		
		for(int i=0;i<marks.length;i++)
		{
			
			System.out.println("ENTER THE MARKS OF SUB"+ (i+1)+" :");
			marks[i]=sc.nextInt();
			sum+=marks[i];
			if(marks[i]<35)
			{
				System.out.println("FAILLED");
			}
			
			
		}
		System.out.println("total marks obtained: "+sum);
		
		double avg = sum / sub;
		
		
		System.out.println("AVERAGE MARKS OF STUDENT: "+avg);
		
       char grade;
       
       if(avg>=35 && avg<55) {
    	   System.out.println("grade D");
    	   
       }
       else if (avg>=55 && avg<70) {
    	   System.out.println("grade C");
       }
       else if (avg>=70 && avg<80) {
    	   System.out.println("grade B");
       }
       else if (avg>=80 && avg<90) {
    	   System.out.println("grade A");
    	   
       }
       else if (avg>=90 && avg<=100) {
    	   System.out.println("grade A");
       }
       else
       {
    	   System.out.println("Student is failled: ");
    	   
       }
		
		
		
		
		
	}

}
