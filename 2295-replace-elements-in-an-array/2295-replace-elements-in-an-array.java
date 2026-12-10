class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        int m=operations.length;

        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=m-1;i>=0;i--){
            if(mp.containsKey(operations[i][1])){
                mp.put(operations[i][0],mp.get(operations[i][1]));
                // mp.remove(operations[i][0]);
            }
            else{
                mp.put(operations[i][0],operations[i][1]);
            }

        }
       
        for(int i=0;i<n;i++){
            if(mp.containsKey(nums[i]))nums[i]=mp.get(nums[i]);
        }
        return nums;
    }
}