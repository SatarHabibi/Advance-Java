public class Inheretance {
public static void main(String[] args) {
   
Student s1=new Student("Rohit", 101);
System.out.println(s1.showhashcode());
System.out.println(s1.hash());
Student s2=new Student("jan", 101);

sout.println(s2.showhashcode());
System.out.println(s2.hash());

    }


}


class Student {

int id;
String name;
Student(String name , int id){
this.name=name;
this.id=id;

}

public String showhashcode(){
    return this.name;
}

public int hash(){
    return name.hashCode();
}


}