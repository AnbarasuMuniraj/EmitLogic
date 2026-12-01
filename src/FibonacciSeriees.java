public class FibonacciSeriees {
    public static void main(String[] args) {
        int n=0;
        int first=0;
        int second=1;
        System.out.println(first);
        System.out.println(second);
        while(n<10){
            int next=first+second;
            first=second;
            second=next;
            System.out.println(next);
            n++;
        }
    }
}
