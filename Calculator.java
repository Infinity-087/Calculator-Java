public class Calculator {

    public boolean isValidOperator(String operation) {
        return operation.equals("+") || operation.equals("-")
                || operation.equals("*") || operation.equals("/");
    }

    public String getOperatorList() {
        return "+, -, *, /";
    }

    public boolean dividesByZero(String operation, double[] numbers) {
        if (operation.equals("/")) {
            for (int i = 1; i < numbers.length; i++) {
                if (numbers[i] == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public double calculate(String operation, double[] numbers) {
        double result = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (operation.equals("+")) {
                result = result + numbers[i];
            } else if (operation.equals("-")) {
                result = result - numbers[i];
            } else if (operation.equals("*")) {
                result = result * numbers[i];
            } else {
                result = result / numbers[i];
            }
        }
        return result;
    }
}
