package com.coforge.day_06_07_26_Prj;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        LinkedList<String> namesList=new LinkedList<String>();
        namesList.add("Shivansh");
        namesList.add("Ram");
        namesList.add("Ram");
        namesList.add("Shyam");
       // namesList.add(null);
        System.out.println(namesList);
        
        namesList.addFirst("Rohit");
        namesList.addLast("Kriti");
        System.out.println(namesList);
        Iterator<String> itr=namesList.iterator();
        while(itr.hasNext()) {
        	System.out.println(itr.next());
        }
        itr=namesList.descendingIterator();
        while(itr.hasNext()) {
        	System.out.println(itr.next());
        }
        System.out.println(namesList.element());
        System.out.println(namesList.removeLast());
        System.out.println(namesList.indexOf(itr));
        System.out.println(namesList.offer("Mona"));
        System.out.println(namesList);
        namesList.addLast("Mona");
        System.out.println(namesList);
        System.out.println(namesList.add("Nicolas"));
        System.out.println(namesList);
        System.out.println(namesList.offerFirst("MAX"));
        System.out.println("Peak Name" + namesList.peek());
//        LinkedList<String> list=namesList.reversed() ;
//        System.out.println(list);
        LinkedList<String> list=(LinkedList<String>) namesList.clone();
        System.out.println(list);
        System.out.println(namesList.size());
        Collections.sort(namesList);
        System.out.println(namesList);
        
    }
}
