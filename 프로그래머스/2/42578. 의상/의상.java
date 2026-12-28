import java.util.*;
class Solution {
    public int solution(String[][] clothes) {
        Map<String, Integer> count = new HashMap<>();
        
        for(String[] i:clothes){
            count.put(i[1],count.getOrDefault(i[1],0)+1);
        }
        
        int answer = 1;
        
        for(int num:count.values()){
            answer*=(num+1);
        }
        return answer-1;
    }
}