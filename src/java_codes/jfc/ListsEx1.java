package java_codes.jfc;

import java.util.*;

public class ListsEx1 {

	public static void main(String[] args) {
		
		List list1 = new ArrayList();  //the movement not passed type is colled generics
             list1.add(10);
             list1.add("Anand");
             list1.add("Maharashtra");
             list1.add(new int [] {10,20,3,30});
             
             list1.add(2, "Rajuu");
             list1.add(3, null);
             
             System.out.println(list1.get(2));
             list1.set(4, "Appa");
             
             list1.remove(5);
             list1.addLast(11);
           // list1.contains("Anand");
            boolean b = list1.contains("Anand");
            System.out.println(b);
            
           System.out.println(list1.size());
           System.out.println(list1.remove("Raju"));
           
           Object [] arr = list1.toArray();
           System.out.println(arr);
            
             
             System.out.println(list1);
             
             Iterator<String> it = list1.iterator();
             while(it.hasNext())
             {
            	 System.out.println(it.next());
             }
             
             System.out.println(it);
             
	}

}
