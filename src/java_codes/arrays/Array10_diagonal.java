package java_codes.arrays;

public class Array10_diagonal {

	public static void main(String[] args) {
		int [] [] arr= new int [5] [5];
		int num=1;
		for (int i=0;i<arr.length;i++) {
			
			for (int j=0;j<arr[i].length;j++) {
				
				if (i==j) {
					arr[i][j]=1;
					
				}
				else {
					
					arr[i][j]=num;
					num++;
//					arr[i][j]=0;
				}
				
				
				System.out.print(arr[i][j]+" ");
				
			}
			System.out.println();
		}

	}

}
