package codingquetions;

public class Coding {

	public static void main(String[] args) {
		
		//Reverse The String 
		
		String name="Anand";
		
		char [] arr=name.toCharArray();
		
		for(int i=arr.length-1;i>=0;i--)
		{
			System.out.print(arr[i]);
		}
	}

}
