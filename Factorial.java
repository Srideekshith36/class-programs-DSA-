
import java.util.Scanner;

class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

   int n;
   int factoriaal = 1;
System.out.println("enter number");
n = sc.nextInt();
for (int i = 1; i <=n ; i++)
{
factoriaal =  factoriaal * i;
}
System.out.println("factorial is " +factoriaal);
sc.close();
    }
}