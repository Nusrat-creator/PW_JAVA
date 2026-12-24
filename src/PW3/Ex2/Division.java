package PW3.Ex2;

public class Division implements ArithmeticExpression{
    private final ArithmeticExpression left;
    private final ArithmeticExpression right;

    public Division(ArithmeticExpression left, ArithmeticExpression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public String asString() {
        return "(" + left.asString() + "/" + right.asString() + ")";
    }

    @Override
    public double asValue() {
        double denominator = right.asValue();
        if (denominator == 0.0) {
            throw new ArithmeticException("Division by zero");
        }
        return left.asValue() / denominator;
    }
}
