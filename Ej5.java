import java.util.Scanner;

public class Ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cont = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0) cont++;
        }
        System.out.println("Múltiplos de 3: " + cont);
    }
}