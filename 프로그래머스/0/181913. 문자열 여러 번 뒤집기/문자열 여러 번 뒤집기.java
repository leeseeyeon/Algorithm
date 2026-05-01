class Solution {
    public String solution(String my_string, int[][] queries) {
        char[] c = my_string.toCharArray();
        
        for (int i=0; i<queries.length; i++) {
            int start = queries[i][0], end = queries[i][1];
            
            while (start<end) {
                char temp = c[start];
                c[start++] = c[end];
                c[end--] = temp;
            }
        }
        
        return new String(c);
    }
}