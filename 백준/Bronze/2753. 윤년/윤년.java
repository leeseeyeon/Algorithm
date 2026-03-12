import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		int year, i;
		Scanner sc = new Scanner(System.in);
		year = sc.nextInt();
		
		if ((year%4==0 && year%100!=0) || year%400 == 0) i=1;
		else i=0;
		
		System.out.println(i);
		
	}
}