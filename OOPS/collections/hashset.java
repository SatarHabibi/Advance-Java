package collections;
import java.util.HashSet;
import java.util.Set;

public class hashset {
    
    public static void main(String[] args) {
        Set<Integer>numbers=new HashSet<>();
        numbers.add(10);
        numbers.add(20);
        //remove duplicat by default
        numbers.add(20);
        //remove element 
        numbers.remove(10);
        //remove all
        numbers.clear();
        //print all
        System.out.println(numbers);
    }
}
