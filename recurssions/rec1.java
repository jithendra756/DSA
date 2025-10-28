package recurssions;

public class rec1 {
    public static void printNumbers(int arr[],int i, int j){
        if(j<=i){
            for(int k=0;k<arr.length;k++){
                System.out.print(arr[k]+" ");
            }
            return;
        }
        int temp = arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        i++;
        j--;
        printNumbers(arr, i, j);
    }
    
}
