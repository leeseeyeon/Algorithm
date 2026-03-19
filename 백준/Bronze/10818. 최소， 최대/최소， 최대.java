import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		int max=-1000000, min=1000000;
		
		int[] str = new int[N];
		
		for (int i=0; i<str.length; i++) {
			str[i] = sc.nextInt();
			
			if (str[i] > max) max = str[i];
			if (str[i] < min) min = str[i];
		}
		
		System.out.printf("%d %d", min, max);
		
		sc.close();

	}

}