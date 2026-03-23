package abstraction;
public class Aggrigation {
    

    public static void main(String[] args) {
Address address=new Address("first_street", "Kabul", "Afghanistan");
 

    }

}
class Address{
    String street;
    String city;
    String country;

    Address(String street, String city , String country){
this.street=street;
this.city=city;
this.country=country;

    }
    public String showaddress()
    {
        return street+city+country;
    }
}
class student {
    int id;
    String name;
    Address address;
    student(int id , String name , Address address)
    {
        this.id=id;
        this.name=name;
        this.address=address;
    }
public void showdata()
{
    System.out.println("your info: "+id+" "+name+" "+address.street+address.city+address.country);

}


}