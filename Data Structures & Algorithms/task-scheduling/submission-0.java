class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];

        for(char task : tasks){
            freq[task - 'A']++;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->Integer.compare(b,a));
        for(int i = 0; i < 26; i++){
            if(freq[i] > 0){
                pq.offer(freq[i]);
            }
        }
        int time = 0;
        List<Integer> temp;
        while(!pq.isEmpty()){
            temp = new ArrayList<>();
            for(int i = 0; i < n+1; i++){
                if(!pq.isEmpty()){
                    temp.add(pq.poll()-1);
                }
            }

            for(int frq : temp){
                if(frq > 0){
                    pq.offer(frq);
                }
            }

            if(pq.isEmpty()){
                time += temp.size();
            }
            else{
                time += n+1;
            }
        }
        return time;
    }
}
