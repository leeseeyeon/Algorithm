import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int sum = 0;
		int X = sc.nextInt(), N = sc.nextInt();
		
		for (int i=0; i<N; i++) {
			int a = sc.nextInt(), b = sc.nextInt();
			sum += a*b;
		}
		
		String ans;
		if (sum == X) ans = "Yes";
		else ans = "No";
		System.out.println(ans);
		sc.close();
	}
}