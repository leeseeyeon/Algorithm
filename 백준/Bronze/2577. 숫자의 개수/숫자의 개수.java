import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int sum = 1;
		
		for (int i=0; i<3; i++) {
			int a = sc.nextInt();
			sum *= a;
		}
		
		int[] arr = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		
				
		while (sum > 0) {
			int i = sum % 10;
			arr[i] += 1;
			sum /= 10;
		}
		
		for (int i=0; i<arr.length; i++) System.out.println(arr[i]);
		
		sc.close();

	}
	
}