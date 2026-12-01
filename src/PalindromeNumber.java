public class PalindromeNumber {
    public static void main(String[] args) {
        int n=121;
        int rev=0;
        int original=n;
        while(n>0){
            rev=rev*10+n%10;
            n=n/10;
        }
        System.out.println(rev);

        if(rev==original){
            System.out.println("it is a palindrome");
        }
        else{
            System.out.println("it is not a palindrome");
        }
    }
}
