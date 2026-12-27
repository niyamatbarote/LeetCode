class Solution {
    public String trafficSignal(int timer) {
        // timer %= 90;
        if(timer > 30 && timer <=90) {
            return "Red";
        } else if(timer==0) {
            return "Green";
        } else if(timer == 30) {
            return "Orange";
        } 
        return "Invalid";
    }
}