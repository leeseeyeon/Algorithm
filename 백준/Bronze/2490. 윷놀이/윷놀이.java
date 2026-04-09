import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		for (int i=0; i<3; i++) {
			int sum = 0;
			for (int j=0; j<4; j++) {
				if (sc.nextInt() == 0) sum++;
			}
			
			char c;
			if (sum == 0) c = 'E';
			else if (sum == 1) c = 'A';
			else if (sum == 2) c = 'B';
			else if (sum == 3) c = 'C';
			else c = 'D';
			
			System.out.println(c);
		}
	}
}
