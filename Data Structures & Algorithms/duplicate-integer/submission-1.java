class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> counts = new HashMap();
        boolean hasDuplicate = false;
        for(int num: nums){
            counts.put(num, counts.getOrDefault(num, 0)+ 1);
        }
        for(int count: counts.values()){
            if(count>1)
                return true;
        }
        return false;
    }
}