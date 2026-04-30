
import java.util.Scanner;
public class Max3 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt(),y=sc.nextInt(),z=sc.nextInt();

        if(x>=y&&x>=z){
            System.out.println(x+" is max");
        }else if(y>=z&&y>=x){
            System.out.println(y+" is max");
        }
            else{
            System.out.println(z+" is max");
        }
    }
}
