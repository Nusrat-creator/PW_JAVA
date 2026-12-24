package PW3.Ex2;

public class Product implements ArithmeticExpression{
    private final ArithmeticExpression left;
    private final ArithmeticExpression right;

    public Product(ArithmeticExpression left, ArithmeticExpression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public String asString() {
        return "(" + left.asString() + "*" + right.asString() + ")";
    }

    @Override
    public double asValue() {
        return left.asValue() * right.asValue();
    }
}
