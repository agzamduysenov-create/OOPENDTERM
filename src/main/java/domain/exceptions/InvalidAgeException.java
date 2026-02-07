package domain.exceptions;

public class InvalidAgeException extends RuntimeException {

    private final int invalidAge;

    public InvalidAgeException(String message, int age) {
        super(message);
        this.invalidAge = age;
    }

    public InvalidAgeException(int age) {
        super("Invalid age provided: " + age + ". Age must be positive.");
        this.invalidAge = age;
    }

    public int getInvalidAge() {
        return invalidAge;
    }

    @Override
    public String toString() {
        return "InvalidAgeException: " + getMessage() + " (Age: " + invalidAge + ")";
    }
}