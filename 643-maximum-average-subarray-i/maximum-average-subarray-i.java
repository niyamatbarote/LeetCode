class Solution {
    public double findMaxAverage(int[] arr, int k) {
        int n = arr.length;

        // Base Case :
        if ( k>n || k==0) {
            return 0;
        }

        double window = 0;
        // Window Mapping :
        for (int i=0; i<k; i++) {
            window += arr[i];
        }
        
        // gettind avgMax Window :
        double maxAvg = window / k;
        double avgWindow = window / k;
        for(int i=k; i<n; i++) {
            window += ( arr[i] - arr[i-k] );
            avgWindow = window/k;
            maxAvg = Math.max( maxAvg , avgWindow );
        }
        return maxAvg;
    }
}