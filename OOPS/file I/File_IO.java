import java.io.*;
import java.util.Scanner;

public class File_IO{
    public static void main(String[] args)
    {
try {

// FileReader fr=new FileReader("test.txt");
// int ch;
//     while ((ch=fr.read())!=-1) {
//         System.out.print((char)ch);
//     }
// //read many characters
//     char []arr=new char[10];
//     int n=fr.read(arr);
//     System.out.println(n);
//     System.out.println(arr);
//     //read from to specific part
//     fr.read(arr,2,6);
//     System.out.println(arr);
    
    
    
    //file writer methods 
// FileWriter f=new FileWriter("test.txt",true);
// //write characters
// char latter[]={'j','a','d'};
// f.write(latter);
// //write text
// String text="hello world";
// f.write(text);
// //colse file
// f.close();


 //write data to file using printwriter class 
// PrintWriter pw =new PrintWriter(new FileWriter("test.txt",true));
// pw.println("hello satar");
// pw.print("hello");
// pw.printf("name: %s , id :%d","jan",20 );
// pw.close();





    //Scanner class 
    // File f=new File("test.txt");
    // Scanner scan=new Scanner(f);
    // while(scan.hasNextLine()){
    //     //read data line by line
    //     String data=scan.nextLine();
    //     System.out.println(data);
    //     //read data line by line with partitions 
    //     String parts[]=data.split(" ");
    //     System.out.println(parts[1]);
    // } 
    
//Write data instraming mode
// FileOutputStream fos=new FileOutputStream("test.txt",true);
// String data="Hello World";
// fos.write(data.getBytes());
// fos.close();
// //Read data in streaming mode 
// FileInputStream fis=new FileInputStream("test.txt");
// int text;
// while ((text=fis.read())!=-1) {
//     System.out.print((char)text);
// }
// fis.close();
        // File file=new File("test.txt");
        // System.out.println("car write :"+file.canWrite());
        // System.out.println("can read :"+file.canWrite());
        // System.out.println("is exist :"+file.exists());
        // System.out.println("get absoulte path :"+file.getAbsolutePath());
        // System.out.println("get name :"+file.getName());
        // System.out.println("get total space :"+file.getTotalSpace()/(1024*1024*1024));
        // System.out.println("get total space usable :"+file.getUsableSpace()/(1024*1024*1024));
        // System.out.println("get total free space  :"+file.getFreeSpace()/(1024*1024*1024));
        // System.out.println("get file size :"+file.length());
        // System.out.println("get is directory :"+file.isDirectory());
        // System.out.println("file created");
        } catch (Exception e) {
            System.out.println("file error");
        }
        
        
        
        
    }
}