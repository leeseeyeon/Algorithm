import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		int answer = 0;
		
		int start = 1, end = 1;
		int sum = 1;
		while (start <= N && end <= N) {
			if (sum < N) {
				sum += ++end;
			}
			else if (sum > N) {
				sum -= start++;
			}
			else {
				sum -= start++; answer++;
			}
		}
		
		System.out.println(answer);
	}
}
