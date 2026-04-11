import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char[] c = {'E', 'A', 'B', 'C', 'D'};
		
		for (int i=0; i<3; i++) {
			int sum = 0;
			for (int j=0; j<4; j++) {
				if (sc.nextInt() == 0) sum++;
			}
			
			System.out.println(c[sum]);
		}
	}
}
