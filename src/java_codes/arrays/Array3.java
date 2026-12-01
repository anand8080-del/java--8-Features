package java_codes.arrays;
import java.util.*;

public class Array3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int phy=sc.nextInt();
		int chem=sc.nextInt();
		int maths=sc.nextInt();
		
		int [] arr= new int [3];
		
		arr[0]=phy;
		arr[1]=chem;
		arr[2]=maths;
		
		System.out.println("its marks of phy "+phy);
		System.out.println("its marks of chem "+chem);
		System.out.println("its marks of maths "+maths );
		
		int sum_array = (arr[0]+arr[1]+arr[2]);
		int percentage=(arr[0]+arr[1]+arr[2]) / 3;
		System.out.println("sum of an array "+sum_array);
		System.out.println("percentage of an marks " +percentage +"%");
		
		
		
		
	}

}
