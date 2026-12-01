package java_codes.jfc;

import java.util.ArrayList;
import java.util.HashSet;

public class E_hashset2 {
	
	public static void main(String[] args) throws InterruptedException {
		
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(10);
        list.add(10);
        list.add(20);
        list.add(20);
        
        HashSet<Integer> S = new HashSet<Integer>();
        S.addAll(list);
        
        System.out.println(S);
        Thread.sleep(2000);
        
	}
}
