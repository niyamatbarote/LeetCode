class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        boolean[] arr = new boolean[101];
        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0; i<bulbs.size(); i++) {
            arr[bulbs.get(i)] = !arr[bulbs.get(i)];
        }
        for(int i=0; i<arr.length; i++) {
            if(arr[i]) {
                list.add(i);
            }
        }
        return list;
    }
}