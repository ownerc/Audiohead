package exception;

public class InvalidInputException extends Exception {
    public InvalidInputException() {
        super("Os dados inseridos são inválidos. Tente novamente.");
    }
}