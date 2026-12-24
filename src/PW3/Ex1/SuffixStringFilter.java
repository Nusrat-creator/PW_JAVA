package PW3.Ex1;

public class SuffixStringFilter implements StringFilter {
    private final int n;
    public SuffixStringFilter(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        this.n = n;
    }
    @Override
    public String filter(String s) {
        if(s == null || s.isEmpty()) return null;
        int start = Math.max(0, s.length() - n);
        return s.substring(start);
    }
}
