package bs;

import java.util.ArrayList;

public class bsMain {
    public static void main(String[] args) {
        binaryString bs = new binaryString();
        ArrayList<String> res = new ArrayList<>();
        bs.method("", 2, res);

        for(String s: res){
            System.out.println(s);
        }
    }
}
