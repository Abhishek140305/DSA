class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> m = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            m.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int idx = m.get(operations[i][0]);
            nums[idx]=operations[i][1];
            m.remove(operations[i][0]);
            m.put(operations[i][1],idx);
        }
        return nums;
    }
}