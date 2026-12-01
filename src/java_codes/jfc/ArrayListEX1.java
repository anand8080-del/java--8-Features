package java_codes.jfc;

import java.util.ArrayList;

public class ArrayListEX1 {

    public static void main(String[] args) {

        ArrayList<Integer> a1 = new ArrayList<Integer>();

        a1.add(null);                 // allowed, but be careful
        a1.add(10);
        a1.add(1, 12);               // insert at index 1
        a1.add(100);                 // adds at last by default

        for (Integer a : a1) {        // use Integer, not int
            System.out.println(a);
        }
    }
}
