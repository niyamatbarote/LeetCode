class Solution {
    public int secondHighest(String s) {
        int high = -1;
        int sec = -1;

        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(ch>='0' && ch<='9') {
                int num = (int)ch - '0';
                if(num>high) {
                    sec = high;
                    high = num;
                } else if(num>sec && num!=high) {
                    sec = num;
                }
            }
        }
        return sec;
    }
}