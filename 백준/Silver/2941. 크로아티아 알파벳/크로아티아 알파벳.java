import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String s = sc.next(); int cnt = 0;
		char[] c = s.toCharArray(); int size = c.length;

		for (int i=0; i<size;) { 
			switch (c[i]) {
			case 'c':
				if (i+1 < size && (c[i+1] == '=' || c[i+1] == '-')) i+=2; 
				else i++;
				break;
			case 'd':
				if (i+2 < size && c[i+1] == 'z' && c[i+2] == '=') { 
					i+=3; break;
				}
				if (i+1 < size && c[i+1] == '-') i+=2;
				else i++;
				break;
			case 'l':
			case 'n':
				if (i+1 < size && c[i+1] == 'j') i+=2;
				else i++;
				break;
			case 's':
			case 'z':
				if (i+1 < size && c[i+1] == '=') i+=2;
				else i++;
				break;
			default:
				i++; break;
			}
			cnt++;
		}
		System.out.println(cnt);
		sc.close();
	}
}