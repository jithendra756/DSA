package patterns;


public class pattern1 {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number: ");
        // int n = sc.nextInt();
        int n = 5;

        for(int i=0;i<2*n;i++){
            if(i<n){
                for(int s=0;s<n-i-1;s++){
                    System.out.print(" ");
                }
                for(int j=0;j<2*i+1;j++){
                    System.out.print("*");
                }
            }
            else{
                for(int s=0;s<i-n;s++){
                System.out.print(" ");
                }
                for(int j=0;j<((2*n-i-1)*2)+1;j++){
                    System.out.print("*");
                }   
            }
                     
            System.out.println();
        }
    }
    
}
