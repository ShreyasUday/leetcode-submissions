class Solution {
    public int minimumAverageDifference(int[] nums) {
        // if(nums.length == 1) return nums[0];

        int n = nums.length;

        long postSum = 0;
        for(int i = 0; i<n; i++){
            postSum += nums[i];
        }

        long preSum = 0;
        long minDiff = Integer.MAX_VALUE;
        int index = 0;

        for(int i = 0; i<n; i++){
            
            preSum += nums[i];
            postSum -= nums[i];

            long a = preSum/(i+1);
            long b = (i == n-1) ? 0 : postSum/(n-i-1);
            
            long diff = Math.abs(a-b);
            if(minDiff > diff){
                minDiff = diff;
                index = i;
            }

        }
        return index;
    }
}