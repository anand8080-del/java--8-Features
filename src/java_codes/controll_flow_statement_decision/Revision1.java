package java_codes.controll_flow_statement_decision;

import java.util.Scanner;

public class Revision1 {

	public static void main(String[] args) {
		// continue works only inside the loop
          for(int i=0; i<=7;i++)
           {
        	      switch(i)
        	      {
        	      case 1:
        	    	  System.out.println("this is the monday");
        	    	  break;
        	    	  
        	      case 2:
        	    	  System.out.println("this is the tuesday");
        	    	  continue;
        	    	  
        	      case 3:
        	    	  System.out.println("this is the wednseday");
        	    	  break;
        	    	  
        	      case 4:
        	    	  System.out.println("this is the thirsday");
        	    	  continue;
        	    	  
        	      case 5:
        	    	  System.out.println("this is the friday");
        	    	  break;
        	    	  
        	      case 6:
        	    	  System.out.println("this is the saturday");
        	    	  break;
        	    	  
        	      case 7:
        	    	  System.out.println("this is the sunday");
        	    	  break;
        	    	  
        	    	  default :
        	    		  
        	    		 System.out.println("OHHHHHHHHHHHHHHHHHHH");
        	    	  {
        	    		  
        	    	  }
        	      }
           }
	}
}
