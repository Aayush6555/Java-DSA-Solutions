// import java.util.*;
// public class q1 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String s = "physics";
//         for(int j =2;j<4;j++){
//             System.out.println(s.substring(j));
//         }
//     }
// }



// given a string s ,print all the substrings of s
import java.util.*;
public class q1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "abcd";
        for(int i=0;i<=3;i++){
            for(int j =i+1;j<=4;j++){
                System.out.print(str.substring(i,j)+ " ");
            }
            
        }
    }
}