import java.util.*;
public class TraversalInQueue {

    public static void display(Queue<Integer> q){
        int n = q.size();
        for(int i=1;i<=n;i++){
            System.out.print(q.peek()+" ");
            q.add(q.remove());
        }
        System.out.println();    
    }
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        display(q);
        addAtIndex(q,2,60);
        display(q);
        System.out.println(peek(q,2));
        System.out.println(remove(q,3));
        display(q);
    }
    private static void addAtIndex(Queue<Integer> q,int idx, int val ){
        int n = q.size();
        for(int i=1;i<=idx;i++){
            q.add(q.remove());
        }
        q.add(val);
        for(int i=1;i<=n-idx;i++){
            q.add(q.remove());
        }
        

    }

    private static int  peek(Queue<Integer> q,int idx){
        int n=q.size();
        for(int i=1;i<=idx;i++){
            q.add(q.remove());
        }
        int ans = q.peek();
        for(int i=1;i<=n-idx;i++){
            q.add(q.remove());
        }
        return ans;
    }

    private static int remove(Queue<Integer> q,int idx){
        int n = q.size();
        for(int i=1;i<=idx;i++){
            q.add(q.remove());
        }
        int ans = q.remove();
        for(int i=0;i<=q.size()-idx;i++){
            q.add(q.remove());
        }
        return ans;
    }
}
