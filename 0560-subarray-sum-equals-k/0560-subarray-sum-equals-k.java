class Solution {
    // Time: O(N) | Space: O(N)
    public int subarraySum(int[] nums, int k) {
        int count=0;
        int prefixSum=0;
        Map<Integer,Integer> freq= new HashMap<>();
        freq.put(0,1);
        for(int num:nums){
            prefixSum+=num;
            int prevSum=prefixSum-k;
            if(freq.containsKey(prevSum)){count+=freq.get(prevSum);}
            freq.put(prefixSum,freq.getOrDefault(prefixSum,0)+1);
        }
        return count;
    }
}