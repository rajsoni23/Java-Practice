import java.util.Scanner;

public class sumscanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Sum part
        System.out.println("Lets do Addition");
        System.out.println("Enter First number");
        double num1 = scanner.nextDouble();
        System.out.println("Enter second number");
        double num2 = scanner.nextDouble();
        double sum = num1 + num2;
        System.out.println("The sum of numbers " + num1 + " and " + num2 + " is " + sum);
        
        // Subtraction part
        System.out.println("Bhai aaj hum log mil ke subtraction karte hai");
        System.out.println("First number daal bhai");
        int num = scanner.nextInt();
        System.out.println("Bhai ab dusra number daal ");
        int num3 = scanner.nextInt();
        int sub = num - num3;
        System.out.println("bhai " + num + " me se " + num3 + " nikalane par " + sub + " bacha ");

        scanner.close();
    }
}