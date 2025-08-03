package fun.holdon.secs4j.secs2.exception;

public class ErrorFormatException extends Secs2Exception {
    public ErrorFormatException() {
        super();
    }

    public ErrorFormatException(String message) {
        super(message);
    }

    public ErrorFormatException(String message, Throwable cause) {
        super(message, cause);
    }

    public ErrorFormatException(Throwable cause) {
        super(cause);
    }

    protected ErrorFormatException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
