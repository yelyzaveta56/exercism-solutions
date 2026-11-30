class CalculatorConundrum {
    public String calculate(int operand1, int operand2, String operation) {
        int calcResult;
        String output = "";

        if (operation == null) {
            throw new IllegalArgumentException("Operation cannot be null");
        }

        if(operation.isEmpty()){
            throw new IllegalArgumentException("Operation cannot be empty");
        }
        switch(operation){
            case "+":
                calcResult = operand1 + operand2;
               output = operand1 + " + " + operand2 + " = " + calcResult;
                break;
            case "*":
                calcResult = operand1 * operand2;
                output = operand1 + " * " + operand2 + " = " + calcResult;
                break;
            case "/":
                try{
                    calcResult = operand1 / operand2;
                    output = operand1 + " / " + operand2 + " = " + calcResult;
                }catch(ArithmeticException e){
                    throw new IllegalOperationException("Division by zero is not allowed", e);
                }
                break;
             default:
                throw new IllegalOperationException("Operation '" + operation + "' does not exist");
        }
        return output;
    }
}
