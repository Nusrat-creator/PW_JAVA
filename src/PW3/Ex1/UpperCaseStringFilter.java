package PW3.Ex1;

public class UpperCaseStringFilter implements StringFilter {
    @Override
    public String filter(String string) {
        return string.toUpperCase();
    }
}
