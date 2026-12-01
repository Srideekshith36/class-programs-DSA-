
import java.util.Scanner;

class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, result = 1;

        System.out.print("Enter the power: ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            result = result * 3;
        }

        System.out.println("3 power " + n + " = " + result);
        sc.close();
    }
}
