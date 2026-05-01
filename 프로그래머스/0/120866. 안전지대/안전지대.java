class Solution {
    public int solution(int[][] board) {
        int n = board.length;
        
        for (int i=0; i<n; i++) {
            for (int j=0; j<n; j++) {
                if (board[i][j] == 1) {
                    for (int a=i-1; a<=i+1; a++) {
                        for (int b=j-1; b<=j+1; b++) {
                            if (a<0 || a>=n || b<0 || b>=n || board[a][b] == 1) continue;
                            board[a][b] = 2;
                        }
                    } 
                }
            }
        }
        
        int answer = 0;
        for (int i=0; i<n; i++) {
            for (int j=0; j<n; j++) 
                if (board[i][j] == 0) answer++;
        }
        
        return answer;
    }
}