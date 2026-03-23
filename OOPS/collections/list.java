package collections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class list{
    public static void main(String[] args) 
    {
        List<String> people=new ArrayList<>();
        people.add("jan");
        people.add("khan");
        people.add(1,"jan");
        people.add(1,"karim");
        System.out.println(people);

       // print specific element
        System.out.println(people.get(1));
        //update element
        people.set(1, "kalim");
        System.out.println(people.get(1));
      //  remove element
        people.remove("jan");
        people.remove(1);
        //serach
        System.out.println(people.indexOf("kalim"));

        
    }
}