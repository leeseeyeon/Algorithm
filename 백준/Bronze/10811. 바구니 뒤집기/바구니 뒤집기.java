import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		int[] num = new int[N+1];
		
		for (int k=1; k<N+1; k++) num[k] = k;
		
		int M = sc.nextInt();
		for (int k=0; k<M; k++) {
			int i = sc.nextInt();
			int j = sc.nextInt();
			int p = 0;
			
			while (i+p < j-p) {
				num[0] = num[i+p];
				num[i+p] = num[j-p];
				num[j-p] = num[0];
				p++;
			}
		}
		
		for (int k=1; k<N+1; k++) System.out.printf("%d ", num[k]);
		
		sc.close();
	}

}