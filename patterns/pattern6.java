package patterns;

public class pattern6 {
    static void method(int n){
        int pc = 65+n-1;
        for(int i=0;i<n;i++){
            pc = 65+n-i-1;
            for(int j=0;j<=i;j++){
                System.out.format("%c", pc++);
            }
            System.out.println();
        }
    }
}
