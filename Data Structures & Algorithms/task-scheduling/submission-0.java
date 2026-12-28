class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        for(char c : tasks){
            freq[c-'A']++;
        }

        PriorityQueue<Integer> pq =  new PriorityQueue<>((a,b)-> b-a);
        for(int i : freq){
            if(i > 0)
                pq.offer(i);
        }

        int time = 0;
        Queue<int[]> q = new LinkedList<>();
        while(!q.isEmpty() || !pq.isEmpty()){
            time++;
            if(pq.isEmpty())
                time = q.peek()[1];
            else{
                int cnt = pq.poll() - 1;
                if(cnt > 0)
                    q.add(new int[] {cnt,time+n});
            }            

            if(!q.isEmpty() && q.peek()[1] == time)
                pq.add(q.poll()[0]);
        }
        return time;
    }
}
