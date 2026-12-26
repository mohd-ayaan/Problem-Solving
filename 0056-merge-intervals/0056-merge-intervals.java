class Solution {
    public int[][] merge(int[][] intervals) {
        int n=intervals.length;
        Arrays.sort(intervals, (a,b)->Integer.compare(a[0],b[0]));

        List<int[]> res=new ArrayList<>();
        res.add(intervals[0]);
        
        for(int i=1;i<n;i++){
            int currentStart=intervals[i][0];
            int currentEnd=intervals[i][1];
            if(currentStart<=res.get(res.size()-1)[1]){
                res.get(res.size()-1)[1]=Math.max(res.get(res.size()-1)[1],currentEnd);
            }
            else{
                res.add(intervals[i]);
            }
        }
        return res.toArray(new int[0][2]);
    }
}