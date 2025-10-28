package bs;

public class max1smatrix {
    public static int method(int matrix[][]){
        int res = -1;
        int ind = -1;
        int cols = matrix[0].length;
        for(int i=0;i<matrix.length;i++){
            int low = 0, high =cols-1;
            int foccr = -1,loccr = -1;
            while(low<=high){
                int mid = (low+high)/2;

                if(matrix[i][mid]==1){
                    foccr = mid;
                    high = mid -1;
                }else{
                    low = mid + 1;
                }
            }
            if(foccr!=-1){
                loccr = cols-1;
            }
            System.out.println("row "+i+" foccr and loccr "+ foccr+" "+loccr);

            if(foccr == -1 && loccr == -1){
                continue;
            }else{
                int len = loccr - foccr +1;
                if(res<len){
                    res = len;
                    ind = i;
                }
            }
        }
        return ind;
    }
}
