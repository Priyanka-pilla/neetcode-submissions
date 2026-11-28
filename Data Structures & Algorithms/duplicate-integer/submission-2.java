class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> result = new HashMap<>();
        for(int num: nums){
            result.put(num, result.getOrDefault(num, 0) + 1);
        }
        for(int count: result.values()){
            if(count>1)
            return true;
        }
        return false;
    }
}