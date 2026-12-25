package COLLECTION.BasicCollectionMethods.Day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

public class Demo {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(12);
        list.add(15);
        list.add(68);
        list.add(15);

        // System.out.println(list.contains(10));
        list.toArray();
        // System.out.println(list);
        Collections.sort(list);// accending
        // System.out.println(list);

        Collections.sort(list, Collections.reverseOrder());
        // System.out.println(list);// Decending order

        // System.out.println(list.indexOf(10));

        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println("Element :" + iterator.next());

        }
        System.out.println(list);

        list.clear();
        System.out.println(list);

        // LinkedList ka addFirst addLast

        LinkedList<Integer> ll = new LinkedList<>();
        ll.add(10);
        ll.add(52);
        ll.add(8);
        System.out.println(ll);
        ll.addFirst(14);
        System.out.println(ll);
        ll.addLast(89);
        System.out.println(ll);
        Collections.sort(ll);
        System.out.println(ll);

       System.out.println(ll.peek());
       System.out.println(ll);
       System.out.println(ll.poll());
       System.out.println(ll);


    }
}
