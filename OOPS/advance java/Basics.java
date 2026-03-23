import java.math.BigInteger;

public class Basics {
    

    public static void main(String[] args) {

    /* printing message : hello world */

     // === METHOD 1: MANUAL BOXING (Old way) ===
        System.out.println("=== Manual Boxing ===");
        
        int age = 25;
        Integer ageObj = Integer.valueOf(age);  // Convert int → Integer
        System.out.println("Integer object: " + ageObj);
        int objage=ageObj;

        // Convert String to primitive using wrapper classes
        String numStr = "123";
        int num = Integer.parseInt(numStr);  // String → int
        System.out.println("Parsed int: " + num);



   
    }
}

