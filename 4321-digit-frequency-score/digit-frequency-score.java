class Solution {
    public int digitFrequencyScore(int n) {
        
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum =0;

        while(n!=0) {
            map.put( n%10 , map.getOrDefault(n%10,0)+1 );
            n/=10;
        }

        for( Map.Entry<Integer,Integer> e : map.entrySet()) {
            sum+= e.getValue() * e.getKey();
        }
        return sum;
    }
}