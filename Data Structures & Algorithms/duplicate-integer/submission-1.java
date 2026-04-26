class Solution {
    public boolean hasDuplicate(int[] nums) {
        for(int i=0;i<nums.length; i++){
            int num1=nums[i];
            for(int j=i + 1;j<nums.length;j++){
                if(num1==nums[j]){
                    return true;
                }
            }

       
        }
         return false;
    }
}