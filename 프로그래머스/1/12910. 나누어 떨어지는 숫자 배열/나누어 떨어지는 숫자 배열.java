class Solution {
    public int[] solution(int[] arr, int divisor) {
        int size = 0;
        
        for (int i=0; i<arr.length; i++) {
            if (arr[i]/divisor != 0 && arr[i]%divisor == 0) size++;
            else arr[i] = 0;
        }
        
        if (size == 0) return new int[]{-1};
        else {
            for (int i=0; i<arr.length-1; i++) {
                for (int j=0; j<arr.length-1-i; j++) {
                    if (arr[j] > arr[j+1]) {
                        int temp = arr[j];
                        arr[j] = arr[j+1];
                        arr[j+1] = temp;
                    }
                }
            }
            
            int[] answer = new int[size];
            
            for (int i=0; i<size; i++) {
                answer[i] = arr[arr.length-size + i];
            }
            
            return answer;
        }
    }
}