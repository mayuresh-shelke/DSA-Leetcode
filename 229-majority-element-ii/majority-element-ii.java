class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int num1 = Integer.MIN_VALUE, num2 = Integer.MIN_VALUE;
        int count1 = 0, count2 = 0;
        List<Integer> result = new ArrayList<>();

        for(int i = 0 ; i < nums.length ; i++){
            if(count1 == 0 && nums[i] != num2){
                num1 = nums[i];
                count1++;
            }
            else if(count2 == 0 && nums[i] != num1){
                num2 = nums[i];
                count2++;
            }
            else if(nums[i] == num1){
                count1++;
            }
            else if(nums[i] == num2){
                count2++;
            }
            else{
                count1--;count2--;
            }
        }
        
        count1= 0;
        count2 = 0 ;
        for(int num : nums){
            if(num == num1){
                count1++;
            }
            else if(num == num2){
                count2++;
            }
        }
        if(count1 > (nums.length/3)){
            result.add(num1);
        }
        if(count2 > (nums.length/3)){
            result.add(num2);
        }
        return result;
    }
}