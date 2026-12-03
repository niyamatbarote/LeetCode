class Solution {
    public int dominantIndex(int[] arr) {
        int max = 0;
        int secMax = -1;

        for(int i=1; i<arr.length; i++) {
            if(arr[i] > arr[max] ) {
                secMax =  max;
                max = i;
            } else if(secMax == -1 || arr[i] > arr[secMax]) {
                secMax = i;
            }
        }
        if (secMax == -1) return max; // single element array
        return arr[max] >= 2 * arr[secMax] ? max : -1;
    }
}