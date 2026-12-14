public class Builder {
    public static void main(String[] args) {
        // StringBuilder str = new StringBuilder();
        // str.append("world");
        // System.out.println(str);


        // str.setCharAt(0,'m');
        // System.out.println(str);

        // str.insert(2,'y');
        // System.out.println(str);

        // str.deleteCharAt(0);
        // System.out.println(str);

        StringBuilder sb = new StringBuilder("Physics");
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);

        sb.delete(2,4); // 2 to 3 delete
        System.out.println(sb);

        
    }
}
