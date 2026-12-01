package practice;

public class FindMissingNumber {
	public static void main(String[] args) {
	
		//1)Find Missing Number in Array

		int []arr = {1,2,3,5};
		
		int n=5;
		
		int ActualSum=0;
		
		int ExpectedSum= n*(n+1)/2;
		
		for(int res : arr)
		{
			ActualSum+=res;
		}
		
	     int result = ExpectedSum-ActualSum;
	     
	     System.out.println(result);
	     
	     System.out.println("======================================================");
	     
	     //2)number is palindrome or not 
	     
	     String str="madam";
	     
	     String reverse="";
	     
	     for(int i=str.length()-1;i>=0;i--)
	     {
	    	   reverse=reverse+str.charAt(i);
	     }
	     
	     if(str.equals(reverse))
	     {
	    	   System.out.println("The String is Palindrome");
	     }
	     else 
	     {
	    	 System.out.println("String is not Palindrome");
	     }
	     
	    //3) check the number is Palindrome or not 
	     
	     System.out.println("======================================");
	     
	     int num=121;
	     
	     int original=num;
	     
	     int rev =0;
	     
	     while(num!=0)
	     {
	    	  int digit = num%10;
	    	  
	    	  rev = rev*10 + digit;
	    	  
	    	    num= num/10;
	    	  
	     }
	     
	     if(original==rev)
	     {
	    	 System.out.println("number is palindrome ");
	     }
	     else {
	    	 
	    	 System.out.println("number is not palindrome ");
	     }
	     
	     System.out.println("================================================");
	     
	     
	     //Q4)Check number is prime or not 
	     
	     int num1=17;
	     
	     boolean isPrime=false;
	     
	     for(int i=2;i<num1;i++)
	     {
	    	     if(num1%i==0)
	    	     {
	    	    	   isPrime = false;
	    	     }
	    	     
	    	     else 
	    	     {
	    	    	   isPrime=true;
	    	     }
	     }
	     
	     System.out.println("the number is Prime "+isPrime);
	     
	     System.out.println("================================================");
	     
	     //Q5) find the nth number in Array
	     
	     int [] array = {10,20,20,50,50,80,850,80};
	     int n1=80;
	     
	     boolean isFound=false;
	     
	     for(int i=0;i<array.length;i++)
	     {
	    	    if(array[i]==n1)
	    	    {
	    	    	  isFound=true;
	    	    	  break;
	    	    }
	    	    
	     }
	     
	    if(isFound==true)
	    {
	    	  System.out.println("Number is Found");
	    }
	    else {
	
	    	System.out.println("Number is Not Found");
	    }
	    
	    
	    
	    System.out.println("==============================================================");
	    
	    //Q6) Find Largest Number in Array
	    
	    int arr2[] = {10,20,20,50,50,50,80,60,05,5};
	    
	    int num2=0;
	    
	    for(int i=0;i<arr2.length;i++)
	    {
	    	   if(arr2[i]>num2)
	    	   {
	    		  arr2[i]=num2;
	    	   }
	    }
	    
	    System.out.println(num2);
	    
	}
	
}
