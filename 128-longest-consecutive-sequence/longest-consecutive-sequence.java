class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) 
            return 0;
        Set<Integer> set = new HashSet<>();
        for (int i = 0 ; i < nums.length ; i++){ 
            set.add(nums[i]);
        }
        int count = 0;
        for (int num : set){
            if (!set.contains(num - 1)) {
                int num1 = num;
                int streak = 1;
                while (set.contains(num1 + 1)) {
                    num1++;
                    streak++;
                }
                count = Math.max(count, streak);
            }
        }
        return count;
    }
}