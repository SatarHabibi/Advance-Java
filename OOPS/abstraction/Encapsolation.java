package abstraction;
public class Encapsolation {
    

    public static void main(String[] args) {
    /* printing message : hello world */

    student st1=new student();
    st1.settdata(10, "khan", "jan");
    st1.getdata();
    
    }
}
class student  {
    private int id;
    private String name;
    private String fathername;

    public void settdata(int id , String name , String fathername)
    {
        this.id=id;
        this.name=name;
        this.fathername=fathername;
    }

    public void  getdata()
   {
  System.out.println("your oersonal info:"+id+name+fathername);
   }


    
}
