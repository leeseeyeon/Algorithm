import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		int total = 1;
		
		if (N != 1 && N != 2) {
			for (int i=1; i<=N/2+1; i++) {
				int sum = 0;
				for (int j=i; sum<N; j++) {
					sum += j;
				}
				if (sum == N) total++;
			}
		}
		System.out.println(total);
	}
}
