class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> hs= new HashSet<>();
        for(int a:nums){
            if(!hs.add(a)){
                return true;
            }
        }
        return false;
    }
}