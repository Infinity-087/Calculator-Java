public class ScientificCalculator extends Calculator {

    public boolean isTrig(String operation) {
        return operation.equalsIgnoreCase("sin") || operation.equalsIgnoreCase("cos")
                || operation.equalsIgnoreCase("tan");
    }

    public boolean isValidOperator(String operation) {
        return super.isValidOperator(operation) || isTrig(operation);
    }

    public String getOperatorList() {
        return super.getOperatorList() + ", sin, cos, tan";
    }

    public double calculateTrig(String operation, double number) {
        if (operation.equalsIgnoreCase("sin")) {
            return Math.sin(number);
        } else if (operation.equalsIgnoreCase("cos")) {
            return Math.cos(number);
        } else {
            return Math.tan(number);
        }
    }
}
