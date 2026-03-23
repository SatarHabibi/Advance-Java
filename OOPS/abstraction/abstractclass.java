package abstraction;
public class abstractclass {
    

public static void main(String[] args) {
        // car mera=new car("afg","mira",4);
        

    }
}
interface flyable {
void fly();
    
}
interface walkable{
    void walk();
}
class airplan implements flyable {

    public void fly(){
        System.out.println("airplane is flying");
    }
}
class bird implements flyable{
    public void fly(){
        System.out.println("bird is flying");
    }
}







//  software s1;
//         s1=new travelsoft("ahmad travel software", "database");
//         s1.showinfo();
//         s1.start();
//         s1.runing();
//         s1.stop();  
// abstract class software {
// private String sotftname;
// private String softtype;
// software(String softname , String softtype)
// {
//     this.sotftname=softname;
//     this.softtype=softtype;
// }
//     public abstract void start();
//     public abstract void stop();
//     public abstract void runing();
//     public void showinfo()
//     {
//         System.out.println("SOFTWARE TYPE: "+softtype+"    SOFTWARE NAME:"+sotftname);
//     }
// }
// class travelsoft extends software{
//     travelsoft(String softname , String softtype)
//     {super(softname,softtype);}
//     public void start()
//     {
//         System.out.println("travel software started");
//         databaseconecction();
//         memoryinitialization();
//     }
//     public void stop()
//     {
// System.out.println("travel software exited");
//     }
//     public void runing()
//     {
// System.out.println("software is runing!");
//     }
//     void databaseconecction()
//     {
//         System.out.println("database connection is established");
//     }
//     void memoryinitialization()
//     {
//         System.out.println("memory initialization is done!");
//     }
// }
