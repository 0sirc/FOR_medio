import java.util.Scanner;

public class Ej6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int inv = 0;

        for (; n != 0; n /= 10) {
            inv = inv * 10 + (n % 10);
        }

        System.out.println(inv);
    }
}