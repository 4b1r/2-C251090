import java.util.Scanner;
public class Greet {
    public static void main(){
       Scanner sc=new Scanner(System.in);
       System.out.println("Whats your name ?");
       String Name=sc.nextLine();
       System.out.println("hello "+Name);
       sc.close();
    }
}
