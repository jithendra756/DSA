package recurssions;

public class lararr{
    public static int method(int arr[]){
        int max = arr[0];

        for(int i=1;i<arr.length;i++){
            max = max<arr[i]?arr[i]:max;
        }
        return max;
    }
}