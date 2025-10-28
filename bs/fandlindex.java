package bs;

public class fandlindex {
    public static void method(int v[], int k){
        int start = 0;
        int end = v.length - 1;
        int res = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (v[mid] == k) {
                res = mid;
                start = mid + 1;

            } else if (k < v[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        System.out.println("res "+ res);
    }
}
