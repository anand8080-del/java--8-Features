package java_codes.jfc;
import java.util.LinkedList;
import java.util.Queue;

public class D_Queue1 {

	public static void main(String[] args) {
		
		//Queue<Integer> que1 = new Queue<Integer>();
		// does not create the object of an interface
		
		Queue<Integer> que1 = new LinkedList<Integer>();
		que1.add(5);
	    que1.offer(10);
	    que1.offer(20);
	    que1.offer(30);
	    que1.offer(40);
	    System.out.println(que1);
	    
	    System.out.println("********************************************************");
	    
	    System.out.println(que1.poll());
	    System.out.println(que1);
	    
	    System.out.println("**************************************************************");
	    
	    System.out.println(que1.peek());
	    //10 is the element at head or front or top
	    
	    while(!que1.isEmpty())
	    {
	    	  System.out.println(que1.poll());
	    	  //iterates the element of Queue
	    }
	    
	    System.out.println(que1.poll());  //if your Queue is Empty and youtry to poll the elements it returns null
	    
	    System.out.println(que1.remove());  //IT THROWS NO SUCH ELEMENT EXCEPTION IF QUEUE IS EMPTY
		
	    System.out.println(que1.peek());  // If your Queue is Empty then it return null
	    
	    System.out.println(que1.element());  //IF YOUR QUEUE IS EMPTY THEN ITS THROWS EXCEPTION NO SUCH ELEMENT 
		
	}
}
