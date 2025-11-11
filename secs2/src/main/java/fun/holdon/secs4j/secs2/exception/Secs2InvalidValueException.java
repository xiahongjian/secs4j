package fun.holdon.secs4j.secs2.exception;

public class Secs2InvalidValueException extends Secs2Exception {
    public Secs2InvalidValueException() {
        super();
    }

    public Secs2InvalidValueException(String message) {
        super(message);
    }

    public Secs2InvalidValueException(String message, Throwable cause) {
        super(message, cause);
    }

    public Secs2InvalidValueException(Throwable cause) {
        super(cause);
    }

    protected Secs2InvalidValueException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
