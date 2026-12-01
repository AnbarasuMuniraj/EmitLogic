public class ArrayIsSorted {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,10,6};
        boolean n=true;
        for(int i=0;i<arr.length;i++) {
            if(arr[i]>arr[i+1]){
                n=false;
                break;
            }
        }
        if(n){
            System.out.println("array is sorted");
        }
        else{
            System.out.println("array is not sorted");
        }
    }
}
