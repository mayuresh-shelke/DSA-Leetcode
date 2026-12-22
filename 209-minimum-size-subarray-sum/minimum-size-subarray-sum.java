class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int s = 0, sum = 0, count = Integer.MAX_VALUE ;
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
            while (sum >= target) {
                count = Math.min(count, i-s+1);
                sum = sum - nums[s];
                s++;
            }
        }
        if(count == Integer.MAX_VALUE ){
            return 0;
        }else{
            return count;
        }
    }
}