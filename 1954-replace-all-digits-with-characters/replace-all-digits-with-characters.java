class Solution {
    public String replaceDigits(String s) {
        char[] ch = s.toCharArray();

        for(int i=0; i<s.length(); i++) {
            char curr = s.charAt(i);
            if(curr < 97) {
                int change = curr - '0';
                ch[i] = (char)(ch[i-1] + change);
            } 
        }
        return new String(ch);
    }
}