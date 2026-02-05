public class PostfixCalculator {

    private IStack<Integer> stack;

    public PostfixCalculator(IStack<Integer> stack) {
        this.stack = stack;
    }

    public int evaluate(String expression) {
        stack.clear();
        String[] tokens = expression.split(" ");

        for (String token : tokens) {

            if (token.matches("\\d")) {
                stack.push(Integer.parseInt(token));
            } else {
                if (stack.size() < 2) {
                    throw new RuntimeException("Operandos insuficientes");
                }

                int b = stack.pop();
                int a = stack.pop();
                int result = applyOperator(a, b, token);
                stack.push(result);
            }
        }

        if (stack.size() != 1) {
            throw new RuntimeException("Expresión inválida");
        }

        return stack.pop();
    }

    private int applyOperator(int a, int b, String operator) {
        switch (operator) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/":
                if (b == 0) throw new ArithmeticException("División entre cero");
                return a / b;
            default:
                throw new RuntimeException("Operador inválido");
        }
    }
}
