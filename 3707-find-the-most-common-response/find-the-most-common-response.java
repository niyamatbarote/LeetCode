class Solution {
    public String findCommonResponse(List<List<String>> list) {
        

        HashMap<String,Integer> map = new HashMap<>();

        for(int i=0; i<list.size(); i++) {
            // Inserting Into HashSet (only UNIQUE Responses) :
            HashSet<String> set = new HashSet<>();
            for(int j =0; j<list.get(i).size(); j++) {
                set.add(list.get(i).get(j));
            }
            // Adding Unique Reviews : Along With Frequencies :
            for(String item : set) {
                map.put(item, map.getOrDefault(item,0)+1);
            }
        }
        int max = 0;
        String mostResp = null;
        for(Map.Entry<String,Integer> e : map.entrySet() ) {
            if(e.getValue()>max || e.getValue() == max && e.getKey().compareTo(mostResp) < 0) {
                max = e.getValue();
                mostResp = e.getKey();
            }
        }
        return mostResp;
    }
}