package bs;

public class floorceil {
    public static void method(int arr[], int k){
        int floor = -1;
        int ceil = -1;
        int low = 0;
        int high = arr.length-1;

        while(low<=high){
            int mid = (low+high)/2;

            if(arr[mid]==k){
                floor = ceil = k;
                break;
            }
            else if(arr[mid]>k){
                ceil = arr[mid];
                high = mid-1;
            }else{
                floor = arr[mid];
                low = mid+1;
            }
        }
        
        System.out.println("Floor and Ceil : "+floor+" "+ceil);
    }
}
