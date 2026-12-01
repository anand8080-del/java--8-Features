 package java_codes;
 
 class Calculator
 {
	 public void add(int i, int j)
	 {
		 System.out.println(10+20);
	 }
	 
	 public void add(int i , int j, int k)
	 {
		System.out.println(10+20+30); 
	 }
	 public void add(int i , int j , int k, int l)
	 {
		 System.out.println(10+20+30+40);
	 }
 }

public class Revision2_2_7_26_Opps5 {

	public static void main(String[] args) {
		
           Calculator cc = new Calculator();
           cc.add(10, 20,3,2);
	}

}
