package patterns;

public class pattern10 {
    static void method(int n){
        int top=0,left=0,right=2*n-2,bottom=2*n-2;
        int arr[][]= new int[2*n-1][2*n-1];
        int k = n;
        while(top<=bottom && left<=right){
            for(int i=left;i<=right;i++){
                arr[top][i]=k;
            }
            top++;
            for(int i=top;i<=bottom;i++){
                arr[i][right]=k;
            }
            right--;
            for(int i=right;i>=left;i--){
                arr[bottom][i]=k;
            }
            bottom--;
            for(int i=bottom;i>=top;i--){
                arr[i][left]=k;
            }
            left++;
            k--;
        }

        for(int i=0;i<2*n-1;i++){
            for(int j=0;j<2*n-1;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
