package patterns;

public class pattern7 {
    static void method(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<2*n;j++){
                if(i!=0){
                    if(j>=(n-i) && j<(2*n-(n-i)))
                        System.out.print(" ");
                    else
                        System.out.print("*");
                }else{
                    System.out.print("*");
                }
            }
            System.out.println();
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<2*n;j++){
                if(i!= 2*n-1){
                    if(j>i && j<(2*n-(i+1)))
                        System.out.print(" ");
                    else
                        System.out.print("*");
                }else{
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
}
