package recurssions;

import java.util.ArrayList;

public class recurMain {
    public static void main(String[] args) {
        combinational c = new combinational();
        ArrayList<Integer> curr = new ArrayList<>();
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        
        c.method(new int[]{2,3,6,7}, 7, 0, 0, curr, res);

        for(ArrayList<Integer> i: res){
            System.out.println(i);
        }
    }
}
