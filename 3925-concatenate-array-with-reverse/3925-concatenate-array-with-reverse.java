class Solution {
    public int[] concatWithReverse(int[] nums) {
        int n = nums.length;
        int[] temp = new int[n*2];
        for(int i = 0; i < n; i++ ){
            temp[i] = nums [i];
        }
        int index = n;
        for(int i = n-1; i>=0; i--){
            temp[index++] = nums[i];
        }
        return temp;
    }
}