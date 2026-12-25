import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            int number1 = 0;
            int number2 = 0;
            int result = 0;
            number1 = sc.nextInt();
            number2 = sc.nextInt();
            result = number1 / number2;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.err.println(e.getMessage());
        }

    }
}
