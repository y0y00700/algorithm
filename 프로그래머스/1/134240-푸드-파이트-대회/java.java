import java.util.Stack;
class Solution {
    public String solution(int[] food) {
        String answer = "";
        Stack<Integer> st = new Stack();
        for(int i=1;i<food.length;i++){
            int m = food[i]/2;
            if(m>0){
                for(int j=0;j<m;j++){
                    st.push(i);
                    answer+=i;
                }
            }
        }
        answer+=0;
        while(!st.isEmpty()){
            answer+=st.pop();
        }
        return answer;
    }
}