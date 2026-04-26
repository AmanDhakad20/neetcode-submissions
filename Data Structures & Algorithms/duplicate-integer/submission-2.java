class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> rep = new HashSet<>();
    for(int num : nums){
        if(rep.contains(num)){
            return true;
        }
        rep.add(num);
    }
    return false;
    }
}