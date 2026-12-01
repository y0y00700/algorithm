class Solution {
    public int solution(int a, int b, int n) {
        int answer = 0;
        int tmpN = n; // 임시
        int m = tmpN/a; // 몫
        int p = tmpN%a; // 나머지
        answer+=b*m;
        while(m>0){
            tmpN = b*m+p;
            m = tmpN/a;
            p = tmpN%a;
            answer+=b*m;
        }

        return answer;
    }
}