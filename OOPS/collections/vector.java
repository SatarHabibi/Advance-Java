package collections;
import java.util.Vector;

public class vector {

    public static void main(String[] args) {
        Vector<String> v=new Vector<>();
        v.add("khan"); v.add("kalim");v.add("samir");
        v.add(2, "jan");
        v.addElement("khan");
        //remove elements
        v.remove(0);  v.remove("samir");
        v.removeAllElements();
        //update element
        v.set(0, "janan");
        //retrive by index
        v.get(1);
        //return capacity of vector
        v.capacity();
        //remove all data
        v.clear();
    

    
    }
}