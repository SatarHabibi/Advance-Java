package collections;
import java.util.ArrayDeque;
import java.util.Deque;
public class dequeue {

    public static void main(String[] args) {
        Deque<String> names=new ArrayDeque<>();
        names.add("khan");
        names.addFirst("jan");
        names.addLast("karim");
        //remove elements
        names.remove();
        names.remove("jan");
        names.removeFirst(); names.removeLast();
        //get elements
        names.getFirst();
        names.getLast();
        //itrate elements
        names.descendingIterator();
        names.iterator();
        
    }
}