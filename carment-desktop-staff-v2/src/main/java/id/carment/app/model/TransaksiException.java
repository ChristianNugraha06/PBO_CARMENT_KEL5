package id.carment.app.model;

public class TransaksiException extends CarmentException {

    public TransaksiException(String message) {
        super(message);
    }

    public TransaksiException(String message, Throwable cause) {
        super(message, cause);
    }
}
