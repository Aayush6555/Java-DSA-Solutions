import java.util.*;
public class winnerCircleGame {
    public int findTheWinner(int n, int k) {
        Queue<Integer> q = new LinkedList<>();
        for(int i=1;i<=n;i++){
            q.add(i);
        }
        while(q.size()>1){
            //K-1 element will be remove and add
            for(int i=1;i<=k-1;i++){
                q.add(q.remove()); 
            }
            q.remove();
            
        }
        return q.peek();
    }
    public static void main(String[] args) {
        
    }
    
}
