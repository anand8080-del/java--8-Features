package java_codes.arrays;
import java.util.Arrays;
public class Array18 {
	public static void main(String []args) {
//		int [] arr= {0,12,23,0,52,0,0};
//		Arrays.sort(arr);
//		
//		for (int num: arr) {
//			
//		    System.out.println(num);
//		}
		
	        int [] arr= {0,50,20,0,0,23,0};
	        int [] result= new int [arr.length];
//	        result[0]=0;
//	        result[3]=0;
//	        result[4]=0;
//	        result[6]=0;
//	        
//	        System.out.println(result[0]);
//	        System.out.println(result[3]);
//	        System.out.println(result[4]);
//	        System.out.println(result[6]);
	        
	        int num=0;
	        
	        for(int i=0;i<arr.length;i++)
	        {
	        	if(arr[i]==0)
	        	{
	        		result[num]=arr[i];
	        		num++;
	        	}
	        	
	        }
	        
	        for(int i=0;i<arr.length;i++)
	        {
	        	if(arr[i]!=0)
	        	{
	        		result[num]=arr[i];
	        		num++;
	        	}
	        }
	        
	        for(int i=0;i<result.length;i++)
	        {
	        	System.out.print(result[i]+" ");
	        }
	        
		}
	
}
	


