class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        HashMap<String,Integer> map1 = new HashMap<>();
        // HashMap<String,Integer> map2 = new HashMap<>();

        for(int i=0; i<list1.length; i++) {
            map1.put(list1[i],i);
        }
        int minInd = Integer.MAX_VALUE;
        int size = 0;
        for(int i=0; i<list2.length; i++) {
            if(map1.containsKey(list2[i])) {
                if(minInd > map1.get(list2[i]) + i ) {
                    minInd =  map1.get(list2[i]) + i;
                    size=1;
                } else if( map1.get(list2[i]) + i == minInd) size++;
            }
        }
        String[] arr = new String[size];
        int k=0;
        for(int i=0; i<list2.length; i++) {
            if(map1.containsKey(list2[i])) {
                if(map1.get(list2[i])+i == minInd) {
                    arr[k++] = list2[i];
                }
            }
            
        }
        
        return arr;
        
    }
}