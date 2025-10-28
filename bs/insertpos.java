package bs;

public class insertpos {
    public static void method(int arr[], int k){
        int lowb = -1;
        int highb = -1;
        int low =0;
        int high = arr.length-1;

        while(low<=high){
            int mid = (low+high)/2;

            if(arr[mid]>=k){
                highb = mid;
                high = mid-1;
            }else{
                lowb = mid;
                low = mid+1;
            }
        }

        if(lowb ==-1){
            System.out.println("Insert pos: "+0);
        }
        else if(highb == -1){   
            System.out.println("Insert pos: "+arr.length);
        }
        else{
            System.out.println("Insert pos: "+ (lowb+1));
        }
    }
}
