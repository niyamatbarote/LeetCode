class Solution {

    public int digitCount(int n) {
        int count=0;
        while(n != 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    public int mult(int dc) {
        int pow = 1;
        for(int i=1; i<dc; i++) {
            pow*=10;
        }
        return pow;
    }

    public int[] separateDigits(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0; i<arr.length; i++) {
            int digit = arr[i];
            int len = digitCount(digit);
            while(len != 0) {
                
                int pow = mult(len);
                list.add(digit/pow);
                digit -= pow*(digit/pow);
                len--;
            }

        }

        int size = list.size();
        int[] ans = new int[size];

        for(int i=0; i<size; i++) {
            ans[i] = list.get(i);
        }
        return ans;
    }
}