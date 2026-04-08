import java.util.ArrayList;

class Solution {
    public int solution(String s) {
        ArrayList<Integer> numArr = new ArrayList<>();
		
		for (int i=0; i<s.length(); ) {
			char c = s.charAt(i);
			
			if (c == 'z') {
				i += 4; numArr.add(0);
				
			}
			else if (c == 'n') {
				i += 4; numArr.add(9);
			}
			else if (c == 'o') {
				i += 3; numArr.add(1);
				
			}
			else if (c == 'e') {
				i += 5; numArr.add(8);
			}
			else if (c == 't') {
				if (s.charAt(i+1) == 'w') {
					i += 3; numArr.add(2);
				}
				else {
					i += 5; numArr.add(3);
				}
			}
			else if (c == 'f') {
				if (s.charAt(i+1) == 'o') {
					i += 4; numArr.add(4);
				}
				else {
					i += 4; numArr.add(5);
				}
				
			}
			else if (c == 's') {
				if (s.charAt(i+1) == 'i') {
					i += 3; numArr.add(6);
				}
				else {
					i += 5; numArr.add(7);
				}
				
			}
			else {
				int n = s.charAt(i++) - '0';
            	numArr.add(n);
			}
		}
		
		int answer = 0, mul = 1;
        for (int i=numArr.size()-1; i>=0; i--) {
            answer += numArr.get(i)*mul;
            mul *= 10;
            
        }
        
        return answer;
    }
}