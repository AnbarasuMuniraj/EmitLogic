public class TwoSum {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,9};
        int n=arr.length;
        int target=10;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n-1;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println(i+" "+j);
                }

            }

        }
    }
}
