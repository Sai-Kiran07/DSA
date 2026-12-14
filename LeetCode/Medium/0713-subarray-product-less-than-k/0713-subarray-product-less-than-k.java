class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k<=1) return 0;
        long product = 1;
        int count = 0;
        int left = 0;
        int right = 0;
        for(right = 0; right < nums.length; right++){
            product *= nums[right];
            while(product >= k){
                product /= nums[left++];
            }
            count += (right - left) + 1;
        }
        return count;
    }
}