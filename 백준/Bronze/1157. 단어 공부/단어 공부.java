import java.util.Scanner;
import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Integer> ar = new ArrayList<>();
		int[] alphabet = new int[26];
		
		String s = sc.next();
		for (char c : s.toCharArray()) {
			char k = 'a';
			if (c>='A' && c<='Z') k = 'A';
			alphabet[c-k]++;
		}
		
		int max = alphabet[0]; ar.add(0);
		for (int i=1; i<26; i++) {
			if (alphabet[i] > max) {
				max = alphabet[i];
				ar = new ArrayList<>();
				ar.add(i);
			}
			else if (alphabet[i] == max) ar.add(i);
		}
		
		System.out.println((ar.size() > 1) ? "?" : (char)(ar.get(0)+'A'));
		sc.close();
	}
}