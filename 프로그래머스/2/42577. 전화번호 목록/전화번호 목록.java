import java.util.*;
class Solution {
    public boolean solution(String[] phone_book) {
        boolean answer = true;
        Set<String> count = new HashSet<>();
        
        for(String i:phone_book){
            count.add(i);
        }
        
        for(String s:phone_book){
            for(int i =1; i<s.length() ; i++){
                String a = s.substring(0,i);
                if(count.contains(a)){
                    return false;
                }
                
            }
            
        }
        return answer;
    }
}