package patterns;

public class pattern4 {
    static void method(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=2*n;j++){
                if(j<=i){
                    System.out.print(j);
                }
                else if(j<(2*n)-i+1)
                    System.out.print("c");
                // if(j>=(2*n)-1)
                // System.out.print(2*n-(j%5)-(n-1));
                else
                {
                    if(j==2*n)
                    System.out.print(1);
                    else
                    System.out.print(2*n-(j%n)-n+1);
                }
            }
            System.out.println();
        }
    }
}
