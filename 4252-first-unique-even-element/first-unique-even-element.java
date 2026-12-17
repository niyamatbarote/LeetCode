class Solution {
    public int firstUniqueEven(int[] arr) {
        
        HashMap<Integer,Integer> map = new HashMap<>();
        int n=arr.length;
        for(int i=0; i<n; i++) {
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }

        for(int i=0; i<n; i++) {
            if( arr[i]%2==0 && map.get(arr[i])==1) {
                return arr[i];
            }
        }
        return -1;
    }
}