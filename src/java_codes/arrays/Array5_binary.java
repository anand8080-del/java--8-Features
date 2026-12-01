package java_codes.arrays;

public class Array5_binary {
	
	public static void binarysearch(int arr[],int key) {
		int start=0;
		int end = arr.length-1;
		while (start<=end) {
			int mid = (start+end)/2;
			System.out.println(mid);
			
			if(arr[mid]==key) {
				System.out.println(mid);
				
				
			}
			if(arr[mid]>key) {
				start= mid +1;
				System.out.println(start);
			}
			else {
				end = mid-1;
				System.out.println(end);
			}
			
		}
		
	}

	public static void main(String[] args) {
	 
		int [] arr= {10,20,30,40,50,60,70};
		int key=10;
		
	
		}

	}


