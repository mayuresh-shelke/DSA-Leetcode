class Solution {
    public int majorityElement(int[] nums) {
        int count = 0 , num1 = 0;
        for(int i = 0 ; i < nums.length ; i++){
            if(count == 0){
                count = 1;
                num1 = nums[i];
            }
            else if(num1 == nums[i]){
                count++;
            }
            else{
                count--;
            }
        }
        count = 0;
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i] == num1){
                count++;
            }
        }
        if(count >(nums.length / 2)){
            return num1;
        }
        return -1;
    }
}