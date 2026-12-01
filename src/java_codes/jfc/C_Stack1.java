package java_codes.jfc;

import java.util.Stack;

public class C_Stack1 {

	public static void main(String[] args) {
		
		Stack<Integer> st1 = new Stack<Integer>();
		st1.push(10);    //4
		st1.push(20);    //3
		st1.push(30);    //2
 		st1.push(40);    //1
		st1.push(50);     //remove 
		
		st1.pop();
//		st1.pop();
//		st1.pop();
//		st1.pop();
//		st1.pop();
//		st1.pop();
		
		System.out.println(st1.search(10));
		System.out.println(st1.empty());
		System.out.println(st1.peek());
		
		st1.remove(2);
		
		System.out.println(st1);
	}

}
