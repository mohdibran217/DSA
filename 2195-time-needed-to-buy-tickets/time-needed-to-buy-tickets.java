class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
      Queue<Integer> dq = new ArrayDeque<>();
      for(int i =0; i<tickets.length; i++){
           dq.offer(i);
      }  
      int time = 0;
      while(!dq.isEmpty()){
        int curr = dq.poll();
        tickets[curr]--;
        time++;
      
     if(curr == k && tickets[curr] ==0){
        return time;
     }
      if(tickets[curr] > 0){
        dq.add(curr);
      }
      
      
      }
      return time;
    }
}