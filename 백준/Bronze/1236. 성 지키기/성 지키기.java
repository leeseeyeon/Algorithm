import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt(), M = sc.nextInt();
		int[] I = new int[N], J = new int[M];
		
		for (int i=0; i<N; i++) {
			String s = sc.next();
			for (int j=0; j<M; j++) {
				if (s.charAt(j) == 'X') {
					I[i] = 1; J[j] = 1;
				}
			}
		}
		
		int sumI = 0;
		for (int i=0; i<N; i++) {
			if (I[i] == 0) sumI++;
		}
		int sumJ = 0;
		for (int j=0; j<M; j++) {
			if (J[j] == 0) sumJ++;
		}
		
		System.out.println(Math.max(sumI, sumJ));
		sc.close();
	}
}
