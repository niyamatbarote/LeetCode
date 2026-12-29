class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> s1 = new Stack<>();
        Stack<Character> s2 = new Stack<>();

        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(s1.isEmpty() && ch != '#') {
                s1.push(ch);
            } else if(ch != '#') {
                s1.push(ch);
            } else if(ch=='#' && !s1.isEmpty()) {
                s1.pop();
            }
        }

        for(int i=0; i<t.length(); i++) {
            char ch = t.charAt(i);
            if(s2.isEmpty() && ch != '#') {
                s2.push(ch);
            } else if(ch != '#') {
                s2.push(ch);
            } else if(ch=='#' && !s2.isEmpty()) {
                s2.pop();
            }
        }

        if(s1.size() != s2.size()) return false;
        if(s1.isEmpty() && s2.isEmpty()) return true;

        while(!s1.isEmpty()) {
            if(s1.peek() != s2.peek()) return false;
            s1.pop();
            s2.pop();
        }
        return true;
    }
}