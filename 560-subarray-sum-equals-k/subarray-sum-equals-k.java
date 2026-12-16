class Solution {
    public int subarraySum(int[] arr, int k) {
        
        int n = arr.length;
        int count = 0;

        // Single Sum Value:
        // for(int i=0; i<n; i++) {
        //     if(arr[i] == k) {
        //         count++;
        //     }
        // }

        for(int l = 1; l<=n; l++) {
            
            int window = 0;
            for(int i =0; i<l; i++) {
                window += arr[i];
            }
            if(window == k) {
                count++;
            }

            for(int i=l; i<n; i++) {
                window = window + arr[i] - arr[i-l];
                if(window == k) {
                    count++;
                }
            }
        }
        return count;
    }
}