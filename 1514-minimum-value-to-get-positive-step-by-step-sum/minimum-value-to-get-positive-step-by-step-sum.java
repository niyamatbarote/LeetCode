class Solution {
    public int minStartValue(int[] arr) {
        int n = arr.length; 
        int[] pre = new int[n];

        int min = arr[0];
        for(int i=0; i<n; i++) {
            if(i==0) {
                pre[i] = arr[i];
                if(pre[i]<min) {
                    min = pre[i];
                }
            } else {
                pre[i] = pre[i-1] + arr[i];
                if(pre[i]<min) {
                    min = pre[i];
                }
            }
        }
        
        if(min > 0) return 1;
        return Math.abs(min-1);
    }
}


// int min = pre[0];
        // for(int i=0; i<n; i++) {
        //     if(pre[i]<min) {
        //         min = pre[i];
        //     }
        // }