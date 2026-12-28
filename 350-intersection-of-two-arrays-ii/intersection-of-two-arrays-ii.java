class Solution {
    public int[] intersect(int[] arr1, int[] arr2) {
        HashMap<Integer,Integer> map1 = new HashMap<>();
        HashMap<Integer,Integer> map2 = new HashMap<>();

        // Array1 
        for(int i=0; i<arr1.length; i++) {
            map1.put(arr1[i],map1.getOrDefault(arr1[i],0)+1);
        }
        // Array2
        for(int i=0; i<arr2.length; i++) {
            map2.put(arr2[i],map2.getOrDefault(arr2[i],0)+1);
        }

        ArrayList<Integer> list = new ArrayList<>();

        // Map Traverse :
        for(Map.Entry<Integer,Integer> e: map1.entrySet()) {
            int diff =0 ;
            if(map2.containsKey(e.getKey())) {
                diff = Math.min(map2.get(e.getKey()), e.getValue());
                for(int i=0; i<diff; i++) {
                    list.add(e.getKey());
                }
            }
        }
        int[] ans = new int[list.size()];
        for(int i=0; i<ans.length; i++) {
            ans[i] = list.get(i);
        }
        return ans;
    }
}