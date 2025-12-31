import java.util.Scanner;
public class Numbers {

    public static boolean prime(int num) {
        if (num <= 1)
            return false;

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = new int[10];

        System.out.println("Enter 10 numbers: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Number" + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        System.out.println("Enter even numbers: ");
        for (int num : numbers) {
            if (num % 2 == 0) {
                System.out.print(num + " ");
            }
        }
        System.out.println("Enter odd numbers: ");
        for (int num : numbers) {
            if (num % 2 != 0) {
                System.out.print(num + " ");
            }
        }

        System.out.println("Enter prime numbers: ");
        for (int num : numbers) {
            if (prime(num)) {
                System.out.print(num + " ");
            }
        }

        input.close();
    }
}




