import java.util.Scanner;
public class evenORodd {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        if(x%2==1){
            System.out.println("Odd");
        }else{
            System.out.println("Even");
        }
    }
}
