package abstraction;
public class Association {
    public static void main(String[] args) {
        car bmw=new car();
        
       
        
    }
    
}

class engine{
    public void start()
    {
        System.out.println("engine is started");
    }
}

class car {

    private engine Eng;
    car(){
        Eng=new engine();
    }
    public void moving()
    {
        Eng.start();
        System.out.println("car is moving....");
    }
}

