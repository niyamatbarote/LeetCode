class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int ec) {
        
        int max = candies[0];
        for(int i=1; i<candies.length; i++) {
            if(candies[i]>max) {
                max = candies[i];
            }
        }

        ArrayList<Boolean> list = new ArrayList<>();
        for(int i = 0; i<candies.length; i++) {
            if(candies[i] + ec >= max) {
                list.add(true);
            } else {
                list.add(false);
            }
        }
        return list;
    }
}