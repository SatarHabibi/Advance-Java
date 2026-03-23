package collections;
import java.util.LinkedHashSet;

public class linkedhashset {
    public static void main(String[] args) {
    LinkedHashSet<String> names=new LinkedHashSet<>();
    names.add("jan");
    names.add("khan");
    names.add("kalim");
    //remove all
    names.clear();
    //remove by position
    names.remove("khan");
    //print all
    System.out.println(names);
    }
}
