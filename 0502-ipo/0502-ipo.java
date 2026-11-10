class Solution {
    static class Project{
        int capital;
        int profit;

        Project(int capital, int profit){
            this.capital=capital;
            this.profit=profit;
        }
    }
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n=profits.length;
        Project[] projects=new Project[n];

        for(int i=0;i<n;i++){
            projects[i]=new Project(capital[i],profits[i]);
        }

        Arrays.sort(projects,(a,b)->Integer.compare(a.capital,b.capital));

        PriorityQueue<Project> pq=new PriorityQueue<>((a,b)->Integer.compare(b.profit,a.profit));
        int profitInd=0;
        for(int i=0;i<k;i++){
            while(profitInd<n && projects[profitInd].capital<=w){
                pq.offer(projects[profitInd]);
                profitInd++;
            }

            if(pq.isEmpty())break;

            w+=pq.poll().profit;
        }
        return w;
    }

}