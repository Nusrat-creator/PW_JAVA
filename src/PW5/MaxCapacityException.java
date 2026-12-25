package PW5;

public class MaxCapacityException extends Exception {
    public MaxCapacityException() {
        super("Stack has reached maximum capacity");
    }

    public MaxCapacityException(String message) {
        super(message);
    }
}