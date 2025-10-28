package bs;

public class upperbound {
    public static void method(int arr[], int k){
        int low=0,high = arr.length-1;
        int res = -1;

        while(low<=high){
            int mid = (low+high)/2;

            if(arr[mid]>=k){
                res = arr[mid];
                high = mid-1;
            }else{
                low = mid+1;
            }
        }

        System.out.println("the upper bound is "+res);
    }
    
}
