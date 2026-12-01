package java_codes.jfc;

import java.util.ArrayDeque;

public class D_ArrayDeque {

	public static void main(String[] args) {
		//Stack operation using ArrayDeque
		ArrayDeque<Integer> Stack= new ArrayDeque<Integer>();
          
		Stack.push(10);
		Stack.push(20);
		Stack.push(30);
		Stack.push(40);
		
		System.out.println(Stack);
		System.out.println(Stack.pop());
		System.out.println(Stack);
		System.out.println(Stack.peek());
		
		//Queue Operation using ArrayDeque
		System.out.println("*********************************************************88");
		ArrayDeque<Integer> Q = new ArrayDeque<Integer>();
		Q.offer(10);
		Q.offer(20);
		Q.offer(30);
		Q.offer(40);
		
		System.out.println(Q);
		System.out.println(Q.poll());
		System.out.println(Q);
		System.out.println(Q.peek());
		
		
	}

}
