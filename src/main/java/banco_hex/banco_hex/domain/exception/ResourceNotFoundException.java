package banco_hex.banco_hex.domain.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException() { }
    public ResourceNotFoundException(String message) {
        super(message);
    }


}