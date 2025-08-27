package exception;

public class OperationCanceledException extends Exception {
    public OperationCanceledException() {
        super("Operação cancelada.");
    }
}
