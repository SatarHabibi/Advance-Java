package collections;
import java.util.Iterator;
import java.util.LinkedList;

public class linkedlist {

    public static void main(String[] args) {
        LinkedList<String> names=new LinkedList<>();
        
        names.add("jan"); names.add("khan");
        //add element first and last element
        names.addFirst("kalim");
        names.addLast("janan");
        //retrive by index , getfirst,getlast elements
        System.out.println(names.get(0));
        System.out.println(names.getFirst());
        System.out.println(names.getLast());
        //remove first,last elements,
        names.remove(); names.removeFirst();
        names.removeLast();
        //update element
        names.set(0, "kasim");
        //print all
        System.out.print(names);
    }
}