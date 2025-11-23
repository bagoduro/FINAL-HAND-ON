package exceptions;

public class EmailDuplicadoException extends RuntimeException {
    public EmailDuplicadoException(String msg) {
        super(msg);
    }
}
