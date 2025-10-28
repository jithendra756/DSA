package recurssions;

public class atoi{

    public int calc(String s, int num){
        if(s.isEmpty()) return num;

        char ch = s.charAt(0);
        if(ch==' '){
            return calc(s.substring(1),num);
        }
        else if(Character.isDigit(ch)){
            return calc(s.substring(1),num*10+(ch-'0'));
        }else{
            return num;
        }
    }
}