class Solution {
    public int[] solution(int n, long left, long right) {
        int[] answer = new int[(int)(right-left)+1];
        
        int p = 0;
        for (long i=left; i<=right; i++) {
            answer[p++] = (i%n <= i/n) ? (int)(i/n)+1 : (int)(i%n)+1;
        }
        
        return answer;
    }
}