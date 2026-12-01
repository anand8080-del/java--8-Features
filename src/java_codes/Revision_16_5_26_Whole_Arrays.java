package java_codes;

public class Revision_16_5_26_Whole_Arrays {
	public static void main(String[] args) {
		
		//Arrays is the collection of similar datatypes which is Linear dataStructure and homogenious dataStructure it can store same type of elements in Array
		//there are three ways to create Array
		//1) Array Declaration: Which is used for fixed size
		//2) Array Initializer : Initialize element directly in Array
		//3) Instance of an Array declaration
	     
		
		//1) Array Declaration
		
		int [] ar= new int[5];    //Array Declaration
		
		ar[0]=10;
		ar[1]=20;
		ar[2]=30;
		ar[3]=40;
		ar[4]=40;
		
		System.out.println(ar[4]);
		//System.out.println(ar[5]);
		// if index not present and you try to get element of this index then ArrayIndexOutOfBoundException Occured.
		
		
	  //2) Array initializer
		
		int [] even= {2,4,6,8,10,12,14,16,18};   //Array initilizer
		//internally jvm Assign index for Array initializer
		
		System.out.println(even[0]);
		
		//3) Instance of an Array
		
		int arr[];

	}

}
