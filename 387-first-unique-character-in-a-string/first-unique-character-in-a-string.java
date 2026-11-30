class Solution {
    public int firstUniqChar(String s) {
        int[] arr = new int[26];

        // Calculate the Freq Linearly :
        for(int i=0; i<s.length(); i++) {
            arr[s.charAt(i) - 'a']++;
        }

        // Searching Linearly to Get FIRST UNIQUE element :
        for(int i=0; i<s.length(); i++) {
            if(arr[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }
}