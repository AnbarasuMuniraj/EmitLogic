public class ReverseANumberUsingRecursionn {
    public static int reverse(int n,int result){
        if(n==0){
            return result;
        }
        result=result*10+n%10;
        return reverse(n/10,result);
    }
    public static void main(String[] args) {
        System.out.println( reverse(1234,0));
    }
}
