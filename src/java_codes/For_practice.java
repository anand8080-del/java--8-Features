package java_codes;import java.util.Scanner;

public class For_practice {
public static void main(String[] args) {


		//CASTING
		double num=100.252554212154545;
		float i= (float) num;
		System.out.println(i);
		
		
		double marks =96.6356;
		int new_marks= (int) marks;
		System.out.println(new_marks);
		
		
		int integers=1010;
		
		
		long j= integers;
		System.out.println(j);
		
		

		//NON PRIMITIVE DATATYPES 
		
		int [] arr=new int [3];
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		System.out.println(arr[2]*5);
		System.out.println(arr.length);
		
		int [] integers1 = {10,20,30,40,50,60};
		System.out.println(integers1.length);
		System.out.println(integers1[2]%2);
		
		char [] anand = new char[5];
		anand[0]='a';
		anand[1]='n';
		anand[2]='a';
		anand[3]='n';
		anand[4]='d';
		System.out.println(anand[1]);
		System.out.println(anand.length);
		
		
		char [] anan= {'a','b','c','d','e'};
		   System.out.println(anan[3]);
		   System.out.println(anan.length);
		   
		   //STRING : IT IS THE COLLECTION OF CHARACTERS OR LATTERS
		   
		   String str= "uwgd376t3g3jyhgdeguy3tduk";
		   System.out.println(str.length());
		   System.out.println(str);
		   
		   String [] anuu= new String[3];
		   anuu[0]="anand";
		   anuu[1]="anand";
		   anuu[2]="anand";
		   System.out.println(anuu[1] + " ❤️ .....");
		   System.out.println(anuu.length);
		   
		   
		   
		   int a = 10;
		   System.out.println(++a + (a++));
		   System.out.println(a);
		   
		   int b= 10;
		  b++; //10
		  --b;  //11-1=10
		  ++b;  //10
		  b--;  //11
		  System.out.println(b++ + (--b) + (b++)  - (b--) + (b++) );
		                    //10 + 10 + 10 + - 11 + 10 => 11
		  System.out.println(b);
		  
		  
		  
		  //RELATIONAL OPERATOR == :its always o/p in the form of of true or false
		  int e =10;
		  int f =10;
		  int g=30;
		  System.out.println(e==f);
		  // in primitive it checks variables 
		  String [] str1 = new String[1];
		  str1[0]="anand";
		 
		  String [] str2 = new String [1];
		  str2[0]="anand";
		  
		  System.out.println(str1[0]==str2[0]);
		  // IN NON PRIMITIVE ITS CHECKS REFFERANCES: LIKE STR1[0] AND STR2[0]
		  
		  
		  
		  
		  
		  
		  // LOGICAL OPERATORS IN JAVA
		  //1) && OPERATOR
		  
		  System.out.println((e<=f) && (f==g) && (e<=10) && (e<=g));
		  
		  
		  //2) or operator
		   
		  System.out.println((e<=f) || (f==g) || (e<=10) && (e<=g));
		  
		  //3) not operator 
		  System.out.println(!((e<=f) || (f==g) || (e<=10) && (e<=g)));
		  
		  
		   // CONTROLL FLOW STATEMENTS IN JAVA:
		  Scanner sc = new Scanner(System.in);
		  
		      double atten  = sc.nextDouble();
		 
		  
		  if (atten>=35 && atten<=65)
		  {
			  System.out.println("the fine is 8000");
		  }
		  
		  else if (atten>65 && atten<=75) {
			  
			  System.out.println("the fine is 6000");
		  }
		  
		  else if (atten>75 && atten<=100)
		  {
			  System.out.println("don't give fine");
		  }
		  
		  else {
			  System.out.println("you not eligible for exam");
		  }
		  
		
		
		Scanner sc1 = new Scanner(System.in);
		
		double payment = sc1.nextDouble();
		
		if (payment>=50000 && payment<=60000) {
			
		     //5% GST
			double GST = payment * 0.05;
			 double amount = payment - GST;
			 double pf = amount-2000;
			 double total_amount = pf;
			 double salary = payment - total_amount;
			 System.out.println("creadited Salary is(inc.tax) "+salary);
			 
			 
		}
		
		else if (payment >60000 && payment<=80000)
		{
			double GST = payment * 0.10;
			double amount = payment-GST;
			double pf = amount-2000;
			double total_amount = payment - pf;
			double salary = payment - total_amount;
			System.out.println("your creadited salary is()inc.tax "+salary);
		}
		else if (payment > 80000 && payment<=100000) {
			double GST = payment * 0.20;
			double amount = payment-GST;
			double pf = amount-2000;
			double total_amount = payment-pf;
			double salary = payment - total_amount;
			
			
		}
		
		else if (payment>100000 && payment <= 400000)
		{
			double GST = payment *0.35;
			double amount = payment-GST;
			
			double pf = amount - 2000;
			double total_amount = payment - pf;
			double salary = payment - total_amount;
			System.out.println(salary);
		}
		else {
			System.out.println("no any TAX required");
			
		}
		
	
		
		//LOOPS IN JAVA:
		// FOR LOOP
	     int sum=0;
	     for (int k=10;k<=20;k++)
	     {
	    	sum=sum+k;  
	    	
	     }
	     System.out.println(sum);
	     
	     
	     
	     
	     
	     for (int l=0;l<=100;l++)
	     {
	    	 
	    	 if(l%2==0)
	    	 {
	    		 System.out.println("its EVEN: "+l);
	    		 sum=sum+l;
	    		 
	    	 }
	    	 
	    	 else 
	    	 {
	    		 System.out.println("its not be a even"+l);
	    	 }
	     } System.out.println(sum);
	     
	     
	     
	     
	    for (double m =1;m<=100;m++)
	    {
	    	if (m%17==0)
	    	{
	    		System.out.println("divisible by 17 is "+m);
	    		sum+=m;
	    		
	    	}
	    }
	    System.out.println(sum);
	    
	    
	    
	    
	    
	    //TABLE OF 47
	       int table=47;
	    for (int z=1;z<=10;z++ )
	    {
	    	System.out.println(table*z);
	    }
	    	 
	   for (int x = 1; x<=10;x++)
	   {
		   
		   for (int mult =1;mult<=10;mult++)
		   {
			   System.out.println(x*mult);
		   }
		   System.out.println("****");
	   }
	   
		  
		  //WHILE LOOP 
	   int an=1;
	   while (an<=10)
	   {
		   System.out.println("anand jagtap");
		   an++;
		   
	   }
	
		// do while loop:
	   
	   
	  /// Scanner sc = new Scanner (System.in);
	 //int ana= sc.nextInt();
	   
	   int ana=1;
	   do{
		   
		   System.out.println("enter your password");
	   }
	  while(ana>10);
	  

	   
	   
	   
	   
	   //PROGRAM OF AN PRIME NU

	   for (int h=2;h<=40;h++)
	   {
		   boolean isprime =true;
		   for (int v=2;v<h;v++)
		   {
			   if(h%v==0)
			   {
				   isprime = false;
			   }
		   }
		   
		   if (isprime == true )
		   {
			   System.out.println(h);
		   }
	   }
	  
		  
		   
	 	   
		   
		
	}

}
