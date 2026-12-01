import java.util.Scanner;
public class arrayreverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       int n,i;
       System.out.println("enter number of elements");
       n= sc.nextInt();
       int arr[] = new int [n];

       System.out.println("enter the array elements");
       
for ( i=0; i<n; i++){
    arr[i] = sc.nextInt();
}
System.out.println("The array elements are ");
for (i=0; i<n; i++) {
    System.out.println(arr[i]);
}
System.out.println("reversed array is");
for (i= n-1; i>= 0; i--) {
    System.out.println(arr[i]);
}
sc.close();
    }
}
