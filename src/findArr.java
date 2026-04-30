import java.util.Scanner;
public class findArr {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int fn=0,f=13;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]==f){
                fn=1;
            }
        }
        if(fn==1){
            System.out.println("Found");
        }
        else{
            System.out.println("Not Found");
        }

    }
}
