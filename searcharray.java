
import java.util.Scanner;

public class searcharray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the element to search: ");
        int search = sc.nextInt();

        int found = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == search) {
                System.out.println("Element found at position: " + (i + 1));
                found = 1;
                break;
            }
        }

        if (found == 0) {
            System.out.println("Element not found in the array");
        }

        sc.close();
    }
}
