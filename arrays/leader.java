package arrays;

import java.util.*;

public class leader{
    public static void method(int arr[]){
        List<Integer> res = new ArrayList<>();
        int led = arr[arr.length-1];
        res.add(led);
        for(int i=arr.length-2;i>=0;i--){
            if(arr[i]>led){
                led = arr[i];
                res.add(led);
            }
        }

        res = res.reversed();

        for(int i: res){
            System.out.println(i+" ");
        }
    }
}