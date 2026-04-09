import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt(), M = sc.nextInt();
		int[][] ar = new int[N][M];
		
		for (int i=0; i<N; i++) {
			for (int j=0; j<M; j++) {
				ar[i][j] = sc.nextInt();
			}
		}
		
		int K = sc.nextInt();
		
		for (int p=0; p<K; p++) {
			long sum = 0;
			int i = sc.nextInt(), j = sc.nextInt(), x = sc.nextInt(), y = sc.nextInt();
			for (int k=i-1; k<x; k++) {
				for (int t=j-1; t<y; t++) {
					sum += ar[k][t];
				}
			}
			System.out.println(sum);
		}
	}
}
