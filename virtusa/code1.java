public class code1 {
    public static int method(String s){
        int res=0;

        for(int i=1;i<s.length();i++){
            if(s.charAt(i)>=48 && 57>=s.charAt(i) && s.charAt(i-1)>=97 && 122>=s.charAt(i-1)){
                i++;
                while (i<s.length() && s.charAt(i)>=48 && 57>=s.charAt(i)) {
                    i++;
                }
                if(i<s.length() && s.charAt(i)>=97 && 122>=s.charAt(i)){
                    res++;
                }
            }
        }
        return res;
    }
}
