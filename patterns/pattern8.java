package patterns;

public class pattern8 {
    public static void method(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<2*n;j++){
                if(j>i && j<(2*n-i-1)){
                    System.out.print(" ");
                }
                else
                    System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n-2;i>=0;i--){
            for(int j=0;j<2*n;j++){
                if(j>i && j<(2*n-i-1)){
                    System.out.print(" ");
                }
                else
                    System.out.print("*");
            }
            System.out.println();
        }
    }
}
