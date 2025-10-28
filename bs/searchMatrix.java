package bs;

public class searchMatrix {
    public static boolean method(int matrix[][],int target){
        boolean res = false;
        int n = matrix[0].length;
        for(int i=0;i<matrix.length;i++){
            if(target == matrix[i][0] || target == matrix[i][n-1] ){
                return true;
            }
            if(n==2){
                continue;
            }
            if(target>matrix[i][0] && target<matrix[i][n-1]){
                int low = 1, high = n-2;

                while(low<=high){
                    int mid =(low+high)/2;
                    if(matrix[i][mid]==target){
                        return true;
                    }else if(matrix[i][mid]<target){
                        low = mid+1;
                    }else{
                        high = mid -1;
                    }
                }
            }
        }
        return res;
    }
}
