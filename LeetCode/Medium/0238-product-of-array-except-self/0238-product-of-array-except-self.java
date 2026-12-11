class Solution {
    public int[] productExceptSelf(int[] nums) {
        int length = nums.length; 
        int[] ltr = new int[length];
        int[] rtl = new int[length];
        int[] res = new int[length];
        ltr[0] = nums[0];
        rtl[length - 1] = nums[length - 1];
        for(int i = 1; i < length - 1; i++){
            ltr[i] = ltr[i - 1] * nums[i];
        }
        for(int i = length - 2; i >= 1; i--){
            rtl[i] = rtl[i + 1] * nums[i];
        }
        res[0] = rtl[1];
        res[length - 1] = ltr[length - 2];
        for(int i = 1; i < length - 1; i++){
            res[i] = ltr[i - 1] * rtl[i + 1];
        }
        return res;
    }
}