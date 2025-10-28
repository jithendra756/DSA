public class code2 {
    public static int method(String s1, String s2){
        int max = 0;
        int m = s1.length();
        int n = s2.length();
        int arr[][] = new int[m+1][n+1];
        for(int i=0;i<m+1;i++){
            for(int j=0;j<n+1;j++){
                arr[i][j] = (i==0||j==0) ? 0 : (s1.charAt(i-1)==s2.charAt(j-1)?arr[i-1][j-1]+1:0);
                System.out.print(arr[i][j]+" ");

                max = arr[i][j]>max?arr[i][j]:max;
            }
            System.out.println();
        }
        return max;
    }
}
