import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		int M = 0, sum = 0;
		int[] scores = new int[N];
		
		for (int i=0; i<N; i++) {
			scores[i] = sc.nextInt();
			sum += scores[i];
			if (M<scores[i]) M = scores[i];
		}
		
		System.out.println((double)sum/N/M*100);
	}
}