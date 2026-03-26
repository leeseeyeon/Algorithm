import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt(), M = sc.nextInt();
		
		int[] basket = new int[N+1];
		
		for (int p=0; p<M; p++) {
			int i = sc.nextInt(), j = sc.nextInt(), k = sc.nextInt();
			for (int t=i; t<=j; t++) basket[t] = k;
		}
		
		for (int p=1; p<N+1; p++) System.out.printf("%d ", basket[p]);
		sc.close();
	}

}
