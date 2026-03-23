package collections;
import java.util.PriorityQueue;

public class priorityqueue {

    public static void main(String[] args) {
        PriorityQueue<String> names=new PriorityQueue<>();
        names.add("khan");
        names.add("jan");
        //remove elements
        names.remove();
        names.remove("khan");
        //remove element
        names.clear();
        //print all
        System.out.println(names);
    }
}