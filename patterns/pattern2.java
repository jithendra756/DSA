package patterns;

public class pattern2 {
    public static void main(String[] args) {

        int n = 5;
        for(int i=0;i<n*2-1;i++){
            for(int j=0;j<=((i<n)?i:(2*n-i-2));j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
