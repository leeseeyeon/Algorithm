import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		String num = sc.next();
		int sum = 0;
		
		for (int i=0; i<num.length(); i++) {
			char c = num.charAt(i);
			int n = c - '0';
			sum += n;
		}
		System.out.println(sum);
	}
}