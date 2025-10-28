package bs;

public class bloomedFlowers {
    public static int minDays(int[] bd, int m, int k) {
        if(m*k > bd.length){
            return -1;
        }
        int n = bd.length;
        int min = bd[0];
        int max = bd[0];
        int resdays = 0;

        for(int i=0;i<n;i++){
            if(min>bd[i])
                min = bd[i];
            if(max < bd[i])
                max = bd[i];
        }
        int low = min, high = max, mid = 0;
        while(low <= high){
            mid = (low+high)/2;
            int bf = 0;
            int bb = 0;
            for(int i=0;i<n;i++){
                
                while(i<n && bd[i]<=mid){
                    bb++;
                    i++;
                }
                if(bb >= k){
                    bf+=(bb/k);
                }
                bb=0;
            }
            if(bf < m){
                low = mid + 1;
            }else{
                resdays = mid;
                high = mid-1;
            }
        }
        return resdays;
    }
}
