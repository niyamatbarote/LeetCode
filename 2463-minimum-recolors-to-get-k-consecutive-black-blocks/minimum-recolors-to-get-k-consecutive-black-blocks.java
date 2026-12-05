class Solution {
    public int minimumRecolors(String s, int k) {
        int n = s.length();

        // Base Case :
        if(k>n || k==0) {
            return 0;
        }

        // Window Creation :
        int blacks = 0;
        for(int i =0; i<k; i++) {
            if(s.charAt(i) == 'B') {
                blacks++;
            }
        }

        if(blacks >= k) return 0;

        // Sliding The Window :
        int whites = k-blacks;
        int minChanges = whites;
        int currChanges = whites;
        for(int i=k; i<n; i++) {
            char newChar = s.charAt(i);
            char old = s.charAt(i-k);
            if(newChar == 'B') currChanges--;
            if(old == 'B') currChanges++;
            
            minChanges = Math.min(currChanges, minChanges);

            if(minChanges <= 0) return 0;
        }
        // return Math.max(minChanges,0);
        return minChanges;
    }
}