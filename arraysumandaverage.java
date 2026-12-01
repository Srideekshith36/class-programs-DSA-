import java.util.Scanner;
public class arraysumandaverage {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n,i;
      int  sum = 0 ;
      
      System.out.println("enter number of elements");
      n = sc.nextInt();
      int arr[] = new int[n];

      System.out.println("enter array elements");
      for (i=0; i<n; i++) {
      arr[i]=sc.nextInt();
      }
System.out.println("sum of array elements is");
for (i=0; i<n; i++){
    
    sum= sum + arr[i];
}
System.out.println("average of elements is");

        double average = (double) sum / n;
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
sc.close();
}
}   