class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        if(n == 1) return 1;

        int[] left = new int[n];
        int[] right = new int[n];

        for(int i = 0; i<n; i++){
            if(i == 0){
                left[i] = 1;
            }
            else if(nums[i-1] <= nums[i]){
                left[i] = left[i-1] + 1;
            }
            else{
                left[i] = 1;
            }
        }

        for(int i = n-1; i>=0; i--){
            if(i == n-1){
                right[i] = 1;
            }
            else if(nums[i+1] >= nums[i]){
                right[i] = right[i+1] + 1;
            }
            else{
                right[i] = 1;
            }
        }
        int res = 0;
        int length = 0;

        for(int i = 0; i<n; i++){
            res = Math.max(res, left[i]);
        }

        for(int i = 0; i<n; i++){
            if(i == 0){
                res = Math.max(res, 1 + right[i+1]);
            }
            else if(i == n-1){
                res = Math.max(res, 1 + left[i-1]);
            }
            else{
                if(nums[i-1] <= nums[i+1]){
                    res = Math.max(res, 1 + left[i-1] + right[i+1]);
                }
                else{
                    res = Math.max(res, Math.max(left[i-1], right[i+1]) + 1);
                }
            }
        }

        return res;
    }
}