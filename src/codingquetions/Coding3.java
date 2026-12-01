package codingquetions;

public class Coding3 {

	public static void main(String[] args) {
		
		//Find The Largest Element In Array
		
		int [] arr = {10,20,20,30,40,50,-55,-11,60,70,80,90};
		
		int num=Integer.MIN_VALUE;
		
		int secondHighest=0;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>num)
			{
				secondHighest=num;
				num=arr[i];
			}
		}
		
		System.out.println(num);
		System.out.println(secondHighest);
		
		System.out.println("=======================FIND SMALLER NUMBER=======================");
		
		int num1=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<num1)
			{
				
				num1=arr[i];
			}
		}
		
		System.out.println(num1);
	}

}
