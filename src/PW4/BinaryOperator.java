package PW4;

public abstract class BinaryOperator implements ArithmeticExpression {
    protected final ArithmeticExpression left;
    protected final ArithmeticExpression right;

    protected BinaryOperator(ArithmeticExpression left, ArithmeticExpression right) {
        this.left = left;
        this.right = right;
    }

    protected abstract String label();

    protected abstract double eval(double leftVal, double rightVal);

    @Override
    public String asString() {
        return "(" + left.asString() + label() + right.asString() + ")";
    }

    @Override
    public double asValue() {
        return eval(left.asValue(), right.asValue());
    }

    @Override
    public String toString() {
        return asString();
    }
}