package java_codes.arrays;

public class Array6 {
	public static void binarysearch(int arr[],int key) {
	int start = 0;
    int end = arr.length - 1;

    while (start <= end) {
        int mid = (start + end) / 2;
        System.out.println(mid);

        if (arr[mid] == key) {
            System.out.println("Element found at index: " + mid);
            
        }

        if (arr[mid] > key) {
            end = mid - 1;   // search left
        } else {
            start = mid + 1; // search right
        }
    }

    System.out.println("Element not found!");
}




	public static void main(String[] args) {
		   int[] arr = {10,20,30,40,50,60,70};
	         // ✅ sort before binary search
	        int key = 50;

	        binarysearch(arr, key);
		
	}

}
