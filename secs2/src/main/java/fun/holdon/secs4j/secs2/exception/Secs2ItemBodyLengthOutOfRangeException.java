package fun.holdon.secs4j.secs2.exception;

public class Secs2ItemBodyLengthOutOfRangeException extends IllegalArgumentException {
    public Secs2ItemBodyLengthOutOfRangeException() {
        super();
    }

    public Secs2ItemBodyLengthOutOfRangeException(String s) {
        super(s);
    }

    public Secs2ItemBodyLengthOutOfRangeException(String message, Throwable cause) {
        super(message, cause);
    }

    public Secs2ItemBodyLengthOutOfRangeException(Throwable cause) {
        super(cause);
    }
}
