class Solution {
    public int removeElement(int[] nums, int val) {


        int i = 0;
        int j = nums.length-1;
        while(i < j){

            if(nums[i] == val){

                nums[i] = nums[j-1];
                j--;
            }else{
                i++;
            }
        }
        return i;
        
    }
}