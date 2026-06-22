import java.util.Scanner;

public class Ej9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean primo = true;

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                primo = false;
                break;
            }
        }

        System.out.println(primo ? "Primo" : "No primo");
    }
}