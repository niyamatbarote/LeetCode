class Solution {
    public boolean isPrefixString(String s, String[] arr) {

        String str = "";
        for(int i=0; i<arr.length; i++) {
            str += arr[i];

            if(str.length() > s.length()) {
                return false;
            }

            if(str.equals(s)) {
                return true;
            }
        }
        if(s.length()>str.length()) return false;
        for(int i = 0; i<s.length(); i++) {
            if(s.charAt(i) != str.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}