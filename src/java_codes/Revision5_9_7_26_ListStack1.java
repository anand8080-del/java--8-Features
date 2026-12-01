package java_codes;

import java.util.Stack;

public class Revision5_9_7_26_ListStack1 {

	public static void main(String[] args) {
	
		Stack<Integer> stk = new Stack<>();
		
		stk.push(10);      
		stk.push(20);      
		stk.push(30);
		stk.push(40);
		stk.push(50);
		
		// ITS STORES LIKE THIS 
		/**
		 * [50]    FIRST REMOVE THIS
		 * [40]    PEEK THIS ELEMENT
		 * [30]
		 * [20]
		 * [10]    FIRST ADDED ELEMENT
		 * 
		 */
		
		System.out.println("Removing the Ekements in stack..."+stk.pop());
		System.out.println("Removing the Ekements in stack..."+stk.pop());
		System.out.println("Removing the Ekements in stack..."+stk.pop());
		System.out.println("Removing the Ekements in stack..."+stk.pop());
		//System.out.println("Removing the Ekements in stack..."+stk.pop());
		//System.out.println("Removing the Ekements in stack..."+stk.pop());
		
		// if stack is empty and you have to try to pop element then its throw EmptyStackException
		
		System.out.println(stk.empty());
		
		System.out.println(stk);
		
		System.out.println("NOW TOP OF THE ELEMENT IS : "+stk.peek());
		
		System.out.println(stk.search(10));
		
		
		//Real Life Example of the Stack is Browser History 
		
		//Last Search your Always be a First
		
		

	}

}
