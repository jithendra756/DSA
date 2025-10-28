package recurssions;

public class palindrome {
    public static void method(String str,int i,int j){
        if(j<=i){
            System.out.println("Palindrome");
            return;
        }
        if(str.charAt(i) != str.charAt(j))
        {
            System.out.println("not Palindrome");
            return;
        }
        method(str, ++i, --j);
    }
    
}
