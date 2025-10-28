package recurssions;

import java.util.ArrayList;

public class susseqsumk {
    public void method(int arr[], int sum, int total, int index,ArrayList<Integer> curr, ArrayList<ArrayList<Integer>> res){
        if(total == sum ){
            res.add(new ArrayList<>(curr));
            return;
        }
        if(index == arr.length || total>sum)
            return;
        curr.add(arr[index]);
        method(arr, sum, total+arr[index], index+1, curr, res);
        curr.remove(curr.size()-1);
        method(arr, sum, total, index+1, curr, res);

    }
}
