package PW4;

public class Product extends BinaryOperator {
    public Product(ArithmeticExpression left, ArithmeticExpression right) {
        super(left, right);
    }

    @Override
    protected String label() {
        return "*";
    }

    @Override
    protected double eval(double left, double right) {
        return left * right;
    }
}