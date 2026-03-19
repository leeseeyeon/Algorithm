import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int score = 0;
		int[] arr = new int[n];
		
		for (int i=0; i<n; i++) {
			int k = 0;
			String quiz = sc.next();
			
			for (int j=0; j<quiz.length(); j++) {
				char c = quiz.charAt(j);
				
				if (c == 'O') {
					k++;
					score += k;
				}
				else k = 0;
			}
			arr[i] = score;
			score = 0;
		}
		
		for (int i=0; i<n; i++) System.out.println(arr[i]);
		sc.close();
	}

}