package fun.holdon.secs4j.secs2.exception;

public class Secs2ErrorFormatException extends Secs2Exception {
    public Secs2ErrorFormatException() {
        super();
    }

    public Secs2ErrorFormatException(String message) {
        super(message);
    }

    public Secs2ErrorFormatException(String message, Throwable cause) {
        super(message, cause);
    }

    public Secs2ErrorFormatException(Throwable cause) {
        super(cause);
    }

    protected Secs2ErrorFormatException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
