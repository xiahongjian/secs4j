package fun.holdon.secs4j.secs2.exception;

public class ItemBodyLengthOutOfRangeException extends IllegalArgumentException {
    public ItemBodyLengthOutOfRangeException() {
        super();
    }

    public ItemBodyLengthOutOfRangeException(String s) {
        super(s);
    }

    public ItemBodyLengthOutOfRangeException(String message, Throwable cause) {
        super(message, cause);
    }

    public ItemBodyLengthOutOfRangeException(Throwable cause) {
        super(cause);
    }
}
