package Q4;

import java.util.Scanner;

public class Q4 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a year: ");
        int year = scanner.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println("Its a leap Year");
        } else {
            System.out.println("Its not a Leap Year");
        }

    }
}
