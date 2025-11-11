package fun.holdon.secs4j.secs2.exception;

public class Secs2IndexOutBoundException extends Secs2Exception {
    public Secs2IndexOutBoundException() {
        super();
    }

    public Secs2IndexOutBoundException(String message) {
        super(message);
    }

    public Secs2IndexOutBoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public Secs2IndexOutBoundException(Throwable cause) {
        super(cause);
    }

    protected Secs2IndexOutBoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
