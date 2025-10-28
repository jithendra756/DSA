package bs;

public class findmin {
    public static void method(int arr[]){
        int n = arr.length;
        int low = 0, high = n-1, mid =0;

        while(low < high){
            mid = (low+high)/2;
            // if(arr[low] <= arr[mid] && arr[mid]<=arr[high] && res>arr[low])
            // {
            //     res = arr[low];
            //     break;
            // }
            if(arr[low]<=arr[mid]){
                low = mid +1 ;
            }else{
                high = mid;
            }
        }

        System.out.println("min: "+low);
    }
}
