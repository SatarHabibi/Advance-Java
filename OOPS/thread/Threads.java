package thread;
public class Threads {
    public static void main(String[] args) {
     
printing p1 =new printing();
p1.start();

}
}
class printing extends Thread{

public void run()
{
    for (int i = 0; i <100; i++) {
        System.out.println("print numbers"+i);
        Thread.yield();
    }
}

}

