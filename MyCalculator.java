import java.util.Scanner;

public class MyCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String startOver = "Y";

        while (startOver.equalsIgnoreCase("Y")) {
            System.out.print("Enter the calculator mode: Standard/Scientific? ");
            String mode = input.next();

            while (!mode.equalsIgnoreCase("Standard") && !mode.equalsIgnoreCase("Scientific")) {
                System.out.println("Invalid mode " + mode);
                System.out.print("Enter the calculator mode: Standard/Scientific? ");
                mode = input.next();
            }

            String operation;

            if (mode.equalsIgnoreCase("Standard")) {
                System.out.println("The calculator will operate in standard mode.");
                System.out.print("Enter '+' for addition, '-' for subtractions, '*' for multiplication, '/' for division: ");
                operation = input.next();

                while (!(operation.equals("+") || operation.equals("-") || operation.equals("*") || operation.equals("/"))) {
                    System.out.println("Invalid operator " + operation);
                    System.out.print("Enter '+' for addition, '-' for subtractions, '*' for multiplication, '/' for division: ");
                    operation = input.next();
                }
            } 
            else {
                System.out.println("The calculator will operate in scientific mode.");
                System.out.print("Enter '+' for addition, '-' for subtractions, '*' for multiplication, '/' for division, 'sin' for sin x, 'cos' for cos x, 'tan' for tan x: ");
                operation = input.next();

                while (!(operation.equals("+") || operation.equals("-") || operation.equals("*") || operation.equals("/")
                        || operation.equalsIgnoreCase("sin") || operation.equalsIgnoreCase("cos")
                        || operation.equalsIgnoreCase("tan"))) {
                    System.out.println("Invalid operator " + operation);
                    System.out.print("Enter '+' for addition, '-' for subtractions, '*' for multiplication, '/' for division, 'sin' for sin x, 'cos' for cos x, 'tan' for tan x: ");
                    operation = input.next();
                }
            }

            double result;

            if (operation.equalsIgnoreCase("sin")) {
                System.out.print("Enter a number in radians to find the sine: ");
                double number = input.nextDouble();
                result = Math.sin(number);
                System.out.println("Result: " + result);
            } 
            else if (operation.equalsIgnoreCase("cos")) {
                System.out.print("Enter a number in radians to find the cosine: ");
                double number = input.nextDouble();
                result = Math.cos(number);
                System.out.println("Result: " + result);
            } 
            else if (operation.equalsIgnoreCase("tan")) {
                System.out.print("Enter a number in radians to find the tangent: ");
                double number = input.nextDouble();
                result = Math.tan(number);
                System.out.println("Result: " + result);
            } 
            else {
                String word;

                if (operation.equals("+")) {
                    word = "add";
                } 
                else if (operation.equals("-")) {
                    word = "subtract";
                } 
                else if (operation.equals("*")) {
                    word = "multiply";
                } 
                else {
                    word = "divide";
                }

                System.out.print("How many numbers do you want to " + word + "?: ");
                int count = input.nextInt();

                while (count < 2) {
                    System.out.print("Please enter 2 or more numbers: ");
                    count = input.nextInt();
                }

                System.out.print("Enter " + count + " numbers: ");
                result = input.nextDouble();
                boolean validCalculation = true;

                for (int i = 2; i <= count; i++) {
                    double number = input.nextDouble();

                    if (operation.equals("+")) {
                        result = result + number;
                    } 
                    else if (operation.equals("-")) {
                        result = result - number;
                    } 
                    else if (operation.equals("*")) {
                        result = result * number;
                    } 
                    else {
                        if (number == 0) {
                            System.out.println("Cannot divide by zero.");
                            validCalculation = false;
                            break;
                        }
                        result = result / number;
                    }
                }

                if (validCalculation) {
                    System.out.println("Result: " + result);
                }
            }

            System.out.print("Do you want to start over? (Y/N) ");
            startOver = input.next();

            while (!startOver.equalsIgnoreCase("Y") && !startOver.equalsIgnoreCase("N")) {
                System.out.print("Please enter Y or N: ");
                startOver = input.next();
            }
        }

        System.out.println("Goodbye");
        input.close();
    }
}