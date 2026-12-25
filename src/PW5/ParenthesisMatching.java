package PW5;

public class ParenthesisMatching {
    private MyStack<Character> stack;
    private String expression;

    public ParenthesisMatching(String expression) {
        this.expression = expression;
        this.stack = new MyStack<>(expression.length());
    }

    public MyStack<Character> getStack() {
        return stack;
    }

    public void setStack(MyStack<Character> stack) {
        this.stack = stack;
    }

    public String getExpression() {
        return expression;
    }

    public void setExpression(String expression) {
        this.expression = expression;
    }

    private static boolean bracketsAreMatching(char c1, char c2) {
        return c1 == '(' && c2 == ')';
    }

    public boolean parse() {
        stack = new MyStack<>(expression.length());

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);

            if (c == '(') {
                try {
                    stack.push(c);
                } catch (MaxCapacityException e) {
                    return false;
                }
            } else if (c == ')') {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (!bracketsAreMatching(top, c)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}