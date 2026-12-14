import java.util.Scanner;

public class MyCalculator {

    public static String readMode(Scanner input) {
        System.out.print("Enter the calculator mode: Standard/Scientific? ");
        String mode = input.next();
        while (!mode.equalsIgnoreCase("Standard") && !mode.equalsIgnoreCase("Scientific")) {
            System.out.println("Invalid mode " + mode);
            System.out.print("Enter the calculator mode: Standard/Scientific? ");
            mode = input.next();
        }
        return mode;
    }

    public static String readOperator(Scanner input, Calculator calculator) {
        System.out.print("Enter an operator (" + calculator.getOperatorList() + "): ");
        String operation = input.next();
        while (!calculator.isValidOperator(operation)) {
            System.out.println("Invalid operator " + operation);
            System.out.print("Enter an operator (" + calculator.getOperatorList() + "): ");
            operation = input.next();
        }
        return operation;
    }

    public static double readNumber(Scanner input) {
        while (!input.hasNextDouble()) {
            System.out.println("Invalid number " + input.next() + ". Try again.");
        }
        return input.nextDouble();
    }

    public static int readCount(Scanner input) {
        System.out.print("How many numbers (2 to 100)? ");
        int count = 0;
        while (count < 2 || count > 100) {
            if (input.hasNextInt()) {
                count = input.nextInt();
            } else {
                input.next();
                count = 0;
            }
            if (count < 2 || count > 100) {
                System.out.print("Please enter a whole number from 2 to 100: ");
            }
        }
        return count;
    }

    public static boolean readStartOver(Scanner input) {
        System.out.print("Do you want to start over? (Y/N) ");
        String answer = input.next();
        while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")) {
            System.out.print("Please enter Y or N: ");
            answer = input.next();
        }
        return answer.equalsIgnoreCase("Y");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Calculator standard = new Calculator();
        ScientificCalculator scientific = new ScientificCalculator();
        CalculationHistory history = new CalculationHistory();
        boolean startOver = true;

        while (startOver) {
            String mode = readMode(input);
            Calculator calculator = standard;
            if (mode.equalsIgnoreCase("Scientific")) {
                calculator = scientific;
            }
            String operation = readOperator(input, calculator);

            if (scientific.isTrig(operation)) {
                System.out.print("Enter a number in radians: ");
                double number = readNumber(input);
                double result = scientific.calculateTrig(operation, number);
                System.out.println("Result: " + result);
                history.add(operation + " " + number + " = " + result);
            } else {
                int count = readCount(input);
                double[] numbers = new double[count];
                System.out.print("Enter " + count + " numbers: ");
                for (int i = 0; i < count; i++) {
                    numbers[i] = readNumber(input);
                }
                if (calculator.dividesByZero(operation, numbers)) {
                    System.out.println("Cannot divide by zero.");
                } else {
                    double result = calculator.calculate(operation, numbers);
                    System.out.println("Result: " + result);
                    String entry = "" + numbers[0];
                    for (int i = 1; i < count; i++) {
                        entry = entry + " " + operation + " " + numbers[i];
                    }
                    history.add(entry + " = " + result);
                }
            }
            startOver = readStartOver(input);
        }
        history.print();
        System.out.println("Goodbye");
        input.close();
    }
}
