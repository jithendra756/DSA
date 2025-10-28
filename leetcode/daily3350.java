
public class daily3350 {

    static boolean check(int n, int k, int[] dp) {
        // If k is 0, it's trivial, but the loop range prevents k=0.
        if (k == 0) return true; 

        // The combined length of the two adjacent subarrays is 2k.
        // The first subarray starts at 'a' and ends at 'a + k - 1'.
        // The second subarray starts at 'a + k' and ends at 'a + 2k - 1'.
        // The last possible starting index 'a' is when a + 2k - 1 = n - 1, 
        // so a = n - 2k. We iterate up to and including n - 2k.
        
        for (int a = 0; a <= n - 2 * k; a++) {
            // End index of the first subarray: nums[a...a+k-1]
            int end1 = a + k - 1;
            // End index of the second subarray: nums[a+k...a+2k-1]
            int end2 = a + 2 * k - 1;

            // The first subarray nums[a...a+k-1] is strictly increasing if 
            // the length of the increasing subarray ending at 'end1' is at least k.
            boolean firstIncreasing = dp[end1] >= k;

            // The second subarray nums[a+k...a+2k-1] is strictly increasing if
            // the length of the increasing subarray ending at 'end2' is at least k.
            boolean secondIncreasing = dp[end2] >= k;

            if (firstIncreasing && secondIncreasing) {
                return true;
            }
        }

        return false;
    }

    public static int maxIncreasingSubarrays(int nums[]) {
        int n = nums.length;
        if (n < 2) {
            return 0;
        }

        // 1. Pre-calculate DP array: 
        // dp[i] = length of the strictly increasing subarray ending at index i.
        // This is done once in O(n) time.
        int[] dp = new int[n];
        dp[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] > nums[i - 1]) {
                dp[i] = dp[i - 1] + 1;
            } else {
                dp[i] = 1;
            }
        }

        // 2. Binary Search on the Answer (k)
        // Search range for k is [1, floor(n/2)]
        int low = 1;
        int high = n / 2;
        int maxK = 0;

        while (low <= high) {
            int k = low + (high - low) / 2;
            
            // Check if k is a possible length
            if (check(n, k, dp)) {
                maxK = k; // k is possible, store it, and try for a larger k
                low = k + 1;
            } else {
                high = k - 1; // k is not possible, try for a smaller k
            }
        }

        return maxK;
    }
}
