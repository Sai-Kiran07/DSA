class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min = Integer.MAX_VALUE;
        int flag = 0;
        int left = 0;
        int sum = 0;
        for(int right = 0; right < nums.length; right++){
            sum += nums[right];
            while(sum >= target){
                if(min > (right - left) + 1) {
                    min = (right - left) + 1;
                    flag = 1;
                }
                sum -= nums[left++];
            }
        }
        if(flag == 0) return 0;
        return min;
    }
}