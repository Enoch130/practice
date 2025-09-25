import java.util.Scanner;

public class FibonacciSequence {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int number = input.nextInt();

        int first = 0;
        int second = 1;

        for (int i = 1; i <= number; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;

        }
    }
}
