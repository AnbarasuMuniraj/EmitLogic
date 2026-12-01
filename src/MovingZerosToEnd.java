import java.util.Arrays;

public class MovingZerosToEnd {
    public static void main(String[] args) {
        int arr[]={1,0,2,0,4,0};
        int n=arr.length;
        int j=0;
       for(int i=0;i<n;i++){
           if(arr[i]!=0){
               arr[j]=arr[i];
               j++;
           }
       }
       while(j<n){
           arr[j]=0;
           j++;
       }
        System.out.println(Arrays.toString(arr));
    }
}
