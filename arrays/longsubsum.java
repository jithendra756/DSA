package arrays;

public class longsubsum {
    public static int method(int n, int k, int arr[]){
        int res =0;
        int sum=0;
        int i=0,j=0;
        for(j=0;j<n;j++){
            sum+=arr[j];

            while(sum>k){
                sum-=arr[i];
                i++;
            }
            if(sum==k){
                res = Math.max(j-i+1, res);
            }
        }
        return res;
    }
}
