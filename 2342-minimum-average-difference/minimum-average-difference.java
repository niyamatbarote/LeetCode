class Solution {
    public int minimumAverageDifference(int[] arr) {

        int n = arr.length;

        long[] leftSum = new long[n];
        long[] rightSum = new long[n];

        // Prefix Sum For Left to Right :
        for(int i=0; i<n; i++) {
            if(i==0) {
                leftSum[i] = arr[i];
            } else{
                leftSum[i] = leftSum[i-1] + arr[i];
            }
        }

        // Prefix Sum for Right To Left : 
        for(int i=n-1; i>=0; i--) {
            if(i==n-1) {
                rightSum[i] = arr[i];
            } else {
                rightSum[i] = rightSum[i+1] + arr[i];
            }
        }

        // Finding Min Avg Diff :
        int minInd = 0;
        long minAvg = Long.MAX_VALUE;
        
        for(int i =0; i<n; i++) {
            long leftAvg = leftSum[i] / (i+1);
            long rightAvg = 0;

            if(i != n-1) {
                rightAvg = rightSum[i+1] / (n-i-1);
            }
            long currAvg = Math.abs(leftAvg-rightAvg);
            if(currAvg < minAvg) {
                minAvg = currAvg;
                minInd = i;
            }
        }

        return minInd;
    }
}