package bs;

public class koko {
    public static int minEatingSpeed(int[] piles, int h) {
        int max = piles[0];
        for(int i=1;i<piles.length;i++){
            if(max<piles[i]){
                max = piles[i];
            }
        }
        int low = 1,high = max,mid=0,res=max;
        while(low<=high){
            mid = (low+high)/2;
            int ch = 0;
            for(int i=0;i<piles.length;i++){
                if(piles[i]%mid==0){
                    ch= ch + (piles[i]/mid);
                }else{
                    ch += ((piles[i]/mid) + 1);
                }
            }
            if(ch<=h){
                res = mid;
                high = mid-1;
            }else{
                low = mid + 1;
            }
        }
        return res;
    }
}
