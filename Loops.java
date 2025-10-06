import java.util.Scanner;

public class Loops {
   public static void main (String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("1. Enter a number (1-10):");
    int choices = input.nextInt();

    for (int i = 1; i <= 10; i++) {
        System.out.println(choices + "x" + i + "=" + choices*i);
    }


       System.out.println();
    System.out.println("2. Enter a number:");
    int N = input.nextInt();

    int sum = 0;
    int i = 1;

    while (i <= N) {
        sum = sum + i; i++;
    }
       System.out.println("Sum = " + sum);



       System.out.println();
       System.out.println("3. Enter a number:");
       int N2 = input.nextInt();

       int sum2 = 1;
       int i2 = 1;

       do {
           sum2 = sum2 * i2; i2++;
       } while (i2 <= N2);
       System.out.println("Factorial = " + sum2);



       System.out.println();
       System.out.println("4. Enter a number:");
       int N3 = input.nextInt();

       System.out.println("Even numbers:");
       for (int i3 = 1; i3 <= N3; i3++) {
           if (i3 % 2 == 0) {
               System.out.println(i3);
           }
       }
       System.out.println("Odd numbers:");
       for (int i3 = 1; i3 <= N3; i3++) {
           if (i3 % 2 != 0) {
               System.out.println(i3);
           }
       }


       System.out.println();
       System.out.println("5. Enter a number:");
       int N4 = input.nextInt();

       int sum4 = 0;
       int i4;

       while (N4 != 0) {
           i4 = N4 % 10;
           sum4 = sum4 * 10 + i4;
           N4 = N4 / 10;
       }
       System.out.println("Reversed number: " + sum4);






   }

}
