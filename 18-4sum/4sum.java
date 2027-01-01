class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        for (int x = 0; x < (nums.length - 3); x++) {
            if (x > 0 && nums[x] == nums[x - 1]) {
                continue;
            }
            for (int k = x + 1; k < (nums.length - 2); k++) {
                if (k > x + 1 && nums[k] == nums[k - 1]) {
                    continue;
                }
                int i = k + 1, j = nums.length - 1;
                while (i < j) {
                    long sum = (long) nums[x] + nums[k] + nums[i] + nums[j];
                    if (sum < target) {
                        i++;
                    } else if (sum > target) {
                        j--;
                    } else {
                        res.add(Arrays.asList(nums[x], nums[k], nums[i], nums[j]));
                        i++;
                        j--;
                        while (i < j && nums[i] == nums[i - 1]) {
                            i++;
                        }
                        while (i < j && nums[j] == nums[j + 1]) {
                            j--;
                        }
                    }
                }
            }
        }
        return res;
    }
}