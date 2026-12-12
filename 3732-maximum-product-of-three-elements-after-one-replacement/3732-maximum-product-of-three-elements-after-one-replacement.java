class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        long res = 0;
        if(n == 3){
            long fM = 0;
            long sM = 0;
            for(int i = 0; i<3; i++){
                if(Math.abs(nums[i]) > Math.abs(fM)){
                    sM = fM;
                    fM = nums[i];
                }
                else if(Math.abs(nums[i]) > Math.abs(sM)){
                    sM = nums[i];
                }
            }
            res = sM * fM;
            return res < 0 ? res * -100000L : res * 100000L;
        }

        long pre = (long)nums[0] * nums[1];
        long post = (long)nums[n-1] * nums[n-2];
        long both = (long)nums[0] * nums[n-1];
        long best = pre;
        
        if(Math.abs(post) > Math.abs(best)){
            best = post;
        }
        if(Math.abs(both) > Math.abs(best)){
            best = both;
        }


        return best < 0 ? best * -100000L : best * 100000L;
    }
}