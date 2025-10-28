package bs;

import java.util.ArrayList;

public class binaryString {

    public boolean checkBinary(String s){
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)==s.charAt(i-1) && s.charAt(i)=='1'){
                return false;
            }
        }
        return true;
    }
    public void method(String s, int n, ArrayList<String> res){
        if(s.length()==n){
            if(checkBinary(s)){
                res.add(s) ;
            }
            return;
        }

        method(s+"0", n, res);
        method(s+"1", n, res);
    }
}
