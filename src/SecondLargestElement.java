public class SecondLargestElement {
    public static void main(String[] args) {
        int arr[]={10,50,40,30,60,70,90};
        int n=arr.length;
        int max=Integer.MIN_VALUE;
        int secondmax=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                secondmax=max;
                max=arr[i];
            }
            else if(arr[i]<max & secondmax>arr[i]){
                secondmax=arr[i];
            }
        }
        System.out.println(secondmax);
        System.out.println(max);
    }
}
