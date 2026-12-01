public class ReverseAString {
    public static void main(String[] args) {
        String a="Anbarasu";
        String b=" ";
        for(int i=a.length()-1;i>=0;i--){
            char ch=a.charAt(i);
            b=b+ch;
        }
        System.out.println(b);
    }
}
