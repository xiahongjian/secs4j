package fun.holdon.secs4j.secs2.exception;

public class Secs2TypeCastException extends Secs2Exception{
    public Secs2TypeCastException() {
        super();
    }

    public Secs2TypeCastException(String message) {
        super(message);
    }

    public Secs2TypeCastException(String message, Throwable cause) {
        super(message, cause);
    }

    public Secs2TypeCastException(Throwable cause) {
        super(cause);
    }

    protected Secs2TypeCastException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
