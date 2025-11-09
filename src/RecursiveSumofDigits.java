

import java.util.Scanner;

public class RecursiveSumofDigits {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Please enter a number");
        int number = input.nextInt();

        int sum = sumDigit(number);

        System.out.println("sum of digit : " + sum);

    }

    public static int sumDigit(int number) {

        if (number == 0) {

            return 0;
        } else {
            int lastDigit = number % 10;
            int leftNumber = number / 10;
            return lastDigit + sumDigit(leftNumber);
        }
    }
}