package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.exception.ErrorFormatException;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.*;

public abstract class AbstractItem<T extends Serializable> implements Item<T> {
    public static final int ITEM_BODY_MAX_LENGTH = 0x00ffffff;

    protected ItemHeader header;
    protected ItemBody body;
    protected List<T> values;

    public AbstractItem() {}

    public AbstractItem(FormatCode formatCode, List<T> values) {
        Objects.requireNonNull(formatCode, "formatCode must not be null");
        this.header = new ItemHeader(
                Objects.requireNonNull(formatCode),
                values == null || values.isEmpty()
                        ? 0
                        : (formatCode == FormatCode.LIST ? values.size() : formatCode.getSize() * values.size())

        );
        this.values = values;
        int itemBodyLength = header.getLengthBytes().getItemBodyLength();
        if (itemBodyLength > 0) {
            ByteBuffer buffer = ByteBuffer.allocate(itemBodyLength);
            values.forEach(v -> writeTo(buffer, v));
            body = new ItemBody(buffer.array());
        } else {
            body = new ItemBody(new byte[0]);
        }
    }

    public AbstractItem(FormatCode formatCode, T[] values) {
        this(formatCode, Arrays.asList(values));
    }

    public AbstractItem(FormatCode formatCode) {
        this(formatCode, Collections.emptyList());
    }

    public AbstractItem(FormatCode formatCode, byte[] bytes) {
        this.header = new ItemHeader(formatCode, bytes == null ? 0 : bytes.length);
        this.body = new ItemBody(bytes);
        this.values = bytes == null ? Collections.emptyList() : readFrom(ByteBuffer.wrap(bytes));
    }

    public AbstractItem(byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            throw new IllegalArgumentException("bytes is null or empty");
        }
        ItemHeader itemHeader = new ItemHeader(bytes);
        this.header = itemHeader;
        int itemBodyLength = itemHeader.getItemBodyLength();
        byte numberOfLengthBytes = itemHeader.getFormatByte().getNumberOfLengthBytes();
        if (1 + numberOfLengthBytes + itemBodyLength != bytes.length) {
            throw new ErrorFormatException("bytes length does not match");
        }
        byte[] itemBodyBytes = new byte[itemBodyLength];
        System.arraycopy(bytes, numberOfLengthBytes, itemBodyBytes, 0, itemBodyLength);
        this.body = new ItemBody(itemBodyBytes);
        this.values = readFrom(ByteBuffer.wrap(itemBodyBytes));
    }

    @Override
    public byte[] toBytes() {
        ByteBuffer buffer = ByteBuffer.allocate(1 + header.getItemBodyLength());
        header.writeTo(buffer);
        body.writeTo(buffer);
        return buffer.array();
    }

    @Override
    public int getBodyLength() {
        return header.getLengthBytes().getItemBodyLength();
    }

    @Override
    public Iterator<T> iterator() {
        return getValues().iterator();
    }

    @Override
    public boolean isEmpty() {
        return header.getFormatByte().getNumberOfLengthBytes() == 0;
    }

    @Override
    public FormatCode getFormatCode() {
        return this.header.getFormatByte().getFormatCode();
    }

    @Override
    public ByteBuffer writeTo(ByteBuffer buffer) {
        buffer.put(toBytes());
        return buffer;
    }

    @Override
    public List<T> getValues() {
        if (values == null) {
            ByteBuffer buffer = ByteBuffer.wrap(body.toBytes());
            values = readFrom(buffer);
        }
        return values;
    }
}
