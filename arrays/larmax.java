package arrays;


class larmax {
    public static int method(int arr[]) throws ArraySizeException{
        if(arr.length<2){
            throw new ArraySizeException();
        }
        int max1 = Integer.MIN_VALUE+1;
        int max2= max1-1;
        for(int i=0;i<arr.length;i++){
            if(max1<arr[i]){
                max2 = max1;
                max1=arr[i];
            }
            else if(max2 <arr[i])
                    max2 = arr[i];
        }
        return max2;
        
    }
    
}