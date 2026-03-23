package collections;
import java.util.ArrayList;
import java.util.Iterator;
public class itrator{
public static void main(String[] args) {
     //create collection of names
    ArrayList<String> people=new ArrayList<>();
    people.add("karim");
    people.add("kalim");
    people.add("janan");
    people.add("saboor");
    Iterator <String> i=people.iterator();
    //print all 
    while (i.hasNext()) {
     System.out.println(i.next());
    }
    //remove one element
    while (i.hasNext()) {
      if(i.next().equals("janan"))
      {
        i.remove();
      }
    }
   
   

   






    // //create collection of names
    // ArrayList<String> names=new ArrayList<>();
    // names.add("khan");
    // names.add("jan");
    // names.add("salim");
    // //print collection elements by foreach loop 
    // // internaly java converts to iterator method to itrats
    // for (String name : names) 
    //     {
    //     System.out.println(name);
    //     }
   

}

}