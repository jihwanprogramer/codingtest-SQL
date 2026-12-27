import java.util.*;

class Solution {
    public int solution(int[] nums) {
        Set<Integer> count  = new HashSet<>();
        int answer = 0;
        for(int i:nums){
            count.add(i);
        }
        if(count.size() < nums.length/2){
            answer = count.size();
        }else{
            answer = nums.length/2; 
        }
        
        return answer;
        
    }
}