package PW3.Ex1;

public class PrefixStringFilter implements StringFilter {
    private final int n;

    public PrefixStringFilter(int n) {
        if(n < 0) throw new IllegalArgumentException("N must be NON-NEGATIVE");
        this.n = n;
    }


    @Override
    public String filter(String s) {
        if(s == null || s.isEmpty()) return null;
        int end = Math.min(n, s.length());
        return s.substring(0, end);
    }
}
