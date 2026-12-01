public class ArmstrongNumber {
    public static void main(String[] args) {
        int n=153;
        int count=0;
        int original=n;
        while(n>0){
            count++;
            n=n/10;
        }
        n=original;
        int arms=0;
        while(n>0){
            int digit=n%10;
            arms+=Math.pow(digit,count);
            n=n/10;
        }
if(original==arms){
    System.out.println("it is an armstrong number");
}
else{
    System.out.println("it is not an armstrong number");
}
    }
}
