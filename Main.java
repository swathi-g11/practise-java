import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       System.out.println("How many numbers you want to add?");
       Scanner sc=new Scanner(System.in);

       int n=sc.nextInt();
        int sum=0;
       int[] arr=new int[n];

       System.out.println("Write the numbers:");

       for (int i=0;i<n;i++){
           arr[i]=sc.nextInt();
       }
//       for(int k=0;k<n;k++) {
//           System.out.print(arr[k]+" ");
//       }

        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        System.out.println("The sum is "+sum);

           }
}