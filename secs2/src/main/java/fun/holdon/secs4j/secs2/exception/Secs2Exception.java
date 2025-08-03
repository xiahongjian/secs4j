package fun.holdon.secs4j.secs2.exception;

public class Secs2Exception extends RuntimeException {
    public Secs2Exception() {
        super();
    }

    public Secs2Exception(String message) {
        super(message);
    }

    public Secs2Exception(String message, Throwable cause) {
        super(message, cause);
    }

    public Secs2Exception(Throwable cause) {
        super(cause);
    }

    protected Secs2Exception(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
