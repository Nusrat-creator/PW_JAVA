package PW4;

public class Sum extends BinaryOperator {
    public Sum(ArithmeticExpression left, ArithmeticExpression right) {
        super(left, right);
    }

    @Override
    protected String label() {
        return "+";
    }

    @Override
    protected double eval(double left, double right) {
        return left + right;
    }
}