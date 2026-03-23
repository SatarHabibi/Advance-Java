package abstraction;
public class Abstraction {
 
    public static void main(String[] args)
    {

student st1 =new student();
st1.walking();
st1.eating();
      

    }

}
abstract class humen{

     abstract void  walking();
     abstract void eating();
}
class student extends humen{

public void walking()
{
System.out.println("student can walk");
}
public void eating()
{
System.out.println("student can eat");
}

}
