class Solution {
    public int countSpecialIntegers(int[] arr) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n=arr.length;

        for(int i=0; i<n; i++) {
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }

        int count = 0;
        for(Map.Entry<Integer,Integer> e : map.entrySet()) {
            if(e.getValue()==3) {
                int[] index = new int[3];
                int ind = 0;
                for(int i=0; i<n; i++) {
                    if(arr[i]==e.getKey()) {
                        index[ind] = i;
                        ind++;
                    }
                }
                if(index[2]-index[1]==index[1]-index[0]) {
                    count++;
                }
            }
        }
        return count;
    }
}