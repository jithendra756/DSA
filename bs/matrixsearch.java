package bs;

public class matrixsearch {
    public static boolean searchMatrix(int[][] matrix, int target) {
        int n =matrix[0].length;
        int m = matrix.length;
        int low = 0, high = m*n-1, mid =0;
        System.out.println(low+" "+high);
        while(low <= high){
            mid = (high+low)/2;
            int ele = matrix[mid/n][mid%n];
            if(ele==target){
                return true;
            }else if(ele<target){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        return false;
    }
}
