import java.util.Scanner;

public class avarage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++){
            arr[i]=sc.nextInt();
        }

        int max = arr[0],s=0;
        for (int num : arr) s+=num;
        System.out.println("avarage = " +s/n);
        sc.close();
    }
}