package arrays;


public class ArrayQuetions1 {
        // Q1) find the negative numbers in Array
	public static void main(String[] args) {
	int []arr = {10,20,30,-5,-9,-8,-4,011};
	System.out.println("the negative nubers is : ");
	for(int i=0; i<arr.length;i++)
	{
		if(arr[i]<0)
		{
			System.out.println(arr[i]);
		}
	}
	
	//Q2)FIND THE MAXIMUM NUMBER IN AN ARRAY
	
	int arr2[] = {100,20,300,-40,50,60,80};
	System.out.println("the Maximum Number in Array is : ");
	int max=0;
	for(int i=0;i<arr2.length;i++)
	{
		if(arr2[i]>max)
		{
			max= arr2[i];
		}
	}
	
	System.out.println(max);
	
	//Q3)FIND THE MIN NUMBER IN AN ARRAY
	int [] arr3 = {10,20,30,-40,50,60,-80,-63,45,-12};
	System.out.println("the minimum number is : ");

	int min =Integer.MAX_VALUE;
	
	for(int i=0;i<arr3.length;i++)
	{
		if(arr3[i]<min)
		{
			min=arr3[i];
		}
	}
	System.out.println(min);
	
	//Q4)multiply odd indexed element into 2 and add 10 in even numbers
		
	System.out.println("the o/p of this Quetion is  : ");
     int [] arr4 = {10,20,30,40,50,60};
                  //0 ,1 , 2, 3, 4 ,5
     
     for(int i=0;i<arr4.length;i++)
     {
    	 if(i%2 == 0)
    	 {
    		System.out.print(arr4[i]+10 + " "); 
    	 }
    	 
    	 else {
    		 System.out.print(arr4[i]*2+ " ");
    	 }
     }
	
	
	
	
	
	
	}

}
