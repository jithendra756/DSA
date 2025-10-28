package recurssions;


public class check {
    public boolean method(int arr[], int sum, int total, int index){
        if(total == sum ){
            return true;
        }
        if(index == arr.length || total>sum)
            return false;

        boolean first = false;
        // curr.add(arr[index]);
        first= method(arr, sum, total+arr[index], index+1);
        // curr.remove(curr.size()-1);
        return first || method(arr, sum, total, index+1);

    }
}
