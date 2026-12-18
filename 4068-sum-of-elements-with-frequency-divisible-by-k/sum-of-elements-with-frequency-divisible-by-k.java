class Solution {
    public int sumDivisibleByK(int[] arr, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();

        // Calc Freq :
        for(int i=0; i<arr.length; i++) {
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }

        // Check Freq Div by k & Calc Sum:
        int sum =0;
        for(Map.Entry<Integer,Integer> e : map.entrySet()) {
            if(e.getValue() %k == 0) {
                sum += e.getKey() * e.getValue();
            }
        }
        return sum;
    }
}