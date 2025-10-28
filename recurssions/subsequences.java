package recurssions;

public class subsequences {
    public void method(String o,String s,int i){
        System.out.println(s);
        if(i==o.length()){
            return;
        }
        for(int l = i;l<o.length();l++){
            method(o,s+o.charAt(l)+"",l+1);
        }
    }
}
