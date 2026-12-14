class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k==0) return 0;
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            long product = 1;
            for(int j = i; j < nums.length; j++){
                product *= nums[j];
                if(product < k) sum++;
                else break;
            }
        }
        return sum;
    }
}