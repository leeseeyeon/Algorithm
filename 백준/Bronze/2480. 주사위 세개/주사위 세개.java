import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int a, b, c;
        int sum = 0;
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        
        if (a==b && b==c) {sum = 10000+a*1000;}
        else if (a==b) {sum = 1000+a*100;}
        else if (b==c) {sum = 1000+b*100;}
        else if (c==a) {sum = 1000+c*100;}
        else {
            if (a>b && a>c) {sum = a*100;}
            else if (b>c) {sum = b*100;}
            else {sum = c*100;}
        }
        
        System.out.println(sum);
    }
}