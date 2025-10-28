package patterns;

public class pattern5 {
    static void method(int n){
        int pc=65;

        for(int i=0;i<n;i++){
            pc = 65;
            for(int sp = 0;sp<n-i-1;sp++){
                System.out.print(" ");
            }
            for(int j=0;j<2*i+1;j++){
                if(j<(2*i+1)/2)
                System.out.format("%c", pc++);
                else
                System.out.format("%c", pc--);
            }
            System.out.println();
        }
    }
    
}
