package id.carment.app.model;

public class CarmentException extends Exception {

    public CarmentException(String message) {
        super(message);
    }

    public CarmentException(String message, Throwable cause) {
        super(message, cause);
    }
}
