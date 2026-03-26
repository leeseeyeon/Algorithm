import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int[][] xy = new int[100][100];
		int sum = 0;
		
		for (int i=0; i<4; i++) {
			int x1 = sc.nextInt(), y1 = sc.nextInt(), x2 = sc.nextInt(), y2 = sc.nextInt();
			for (int j=x1; j<x2; j++) {
				for (int k=y1; k<y2; k++) {
					if (xy[j][k] == 1) continue;
					xy[j][k]++;
					sum++;
				}
			}
		}
		System.out.println(sum);
	}
}
