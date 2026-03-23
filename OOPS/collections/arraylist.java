package collections;
import java.util.ArrayList;

public class arraylist{
    public static void main(String[] args) {
        //create arraylist
        ArrayList<String>people=new ArrayList<>();
        people.add("jan");
        people.add("khan");
        //print all
        System.out.println(people);
        //remove all
        people.clear();
        //update specific element
        people.set(1,"kalim");
        //get sprcific element
        System.out.println(people.get(1));
    }
}