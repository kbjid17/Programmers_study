import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        int answer = -1;
        int cnt = 0;
        int max_val = Integer.MIN_VALUE;
        int max_idx = 0;
        
        Queue<Integer> q_val = new LinkedList<Integer>();
        Queue<Integer> q_idx = new LinkedList<Integer>();
        
        for(int i = 0; i < priorities.length; i++){
            q_val.offer(priorities[i]);
            q_idx.offer(i);
        }
            
        
        while(answer == -1) {
            for(int i = 0; i < priorities.length; i++) {
                if(priorities[i] > max_val) {
                    max_val = priorities[i];
                    max_idx = i;
                }
            }
            
            while(!q_val.isEmpty()) {
                int num = q_val.poll();
                int idx = q_idx.poll();
                
                if(num == max_val) {  // 등록된 최댓값을 만났을 경우
                    
                    System.out.println(num + " , idx = " + idx);
                    cnt++;
                    max_val = Integer.MIN_VALUE;
                    if(idx == location) {
                        answer = cnt;
                        break;
                    }
                    else { // priorities[idx] 방출 후 최댓값 다시 계산
                        for(int n : q_val) {
                            if(n > max_val) 
                                max_val = n;
                        }
                    }
                }
                else {
                    q_val.offer(num);
                    q_idx.offer(idx);
                }
            }
            
        }
        
        return answer;
    }
}