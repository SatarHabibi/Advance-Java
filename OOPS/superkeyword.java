
public class superkeyword {

    public static void main(String[] args) {
     
// subclass obj1 =new subclass("jan");

// System.out.println(obj1.add(10, 20));
// System.out.println(obj1.add(10, 20,30));

// obj1.showmessage();

superclass obj1 =new subclass("jan");
obj1.showdata();
obj1.showmessage();



    }

}
class superclass{

    static void showdata()
    {
        System.out.println("data from super class");
    }
String name;
    superclass()
    {
        System.out.println("hello from super class");
    }

    public void showmessage()
    {
        System.out.println("method called from superclass");
    }

}
class subclass extends superclass{

subclass(String message)
{

    System.out.println(message);
    super.showmessage();
}

public int add(int a , int b)
{
    return a+b;
}
public int add(int a , int b , int c )
{
    return a+b+c;
}

public void showmessage()
{
    super.showmessage();
    System.out.println("method called from child");
}
static void showdata()
    {
        System.out.println("data from super class");
    }

}