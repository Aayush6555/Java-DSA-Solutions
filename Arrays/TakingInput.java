import java.util.*;
public class TakingInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Array Size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        // input
        System.out.println("Enter array Elements: ");
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        //output
        for(int i =0;i<n;i++){
            System.out.print(arr[i]*2 + " ");
        }
    }
}
