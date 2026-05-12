package Q1;

import java.util.Scanner;

public class Q1 {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        int a,b,c;
        System.out.println("Enter the first number:");
        a = input.nextInt();
        System.out.println("Enter the second number:");
        b = input.nextInt();
        System.out.println("Enter the third number:");
        c = input.nextInt();

        int smallest = a;
        if (smallest>b){
            smallest =b;

        }
        if (smallest>c) {
            smallest = c;
        }

        System.out.println("Smallest: "+smallest);

    }
}
