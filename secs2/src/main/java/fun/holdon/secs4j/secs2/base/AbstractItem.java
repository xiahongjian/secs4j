package fun.holdon.secs4j.secs2.base;

import fun.holdon.secs4j.secs2.Item;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public abstract class AbstractItem<T extends Serializable> implements Item<T> {
    public static final int ITEM_BODY_MAX_LENGTH = 0x00ffffff;

    protected ItemHeader header;
    protected List<T> values;
    protected byte[] data;

    public AbstractItem() {}

    public AbstractItem(FormatCode formatCode, byte[] bodyBytes) {
        this.values = parseValues(bodyBytes);
        this.header = new ItemHeader(formatCode, calculateItemBodyLength(formatCode, this.values.size()));
    }

    public AbstractItem(FormatCode formatCode, List<T> values) {
        this.values = values == null ? Collections.emptyList() : values;
        this.header = new ItemHeader(formatCode, calculateItemBodyLength(formatCode, this.values.size()));
    }

    public AbstractItem(FormatCode formatCode, T... values) {
        this.values = values == null || values.length == 0
                ? Collections.emptyList()
                : Stream.of(values).collect(Collectors.toList());
        this.header = new ItemHeader(formatCode, calculateItemBodyLength(formatCode, this.values.size()));
    }

    protected List<T> parseValues(byte[] bodyBytes) {
        ByteBuffer buffer = ByteBuffer.wrap(bodyBytes);
        List<T> values = new ArrayList<>();
        while (buffer.hasRemaining()) {
            values.add(readValueFrom(buffer));
        }
        return values;
    }

    private int calculateItemBodyLength(FormatCode formatCode, int eleCount) {
        return formatCode.getSize() * eleCount;
    }

    protected abstract T readValueFrom(ByteBuffer buffer);

    @Override
    public ItemHeader header() {
        return header;
    }

    @Override
    public int size() {
        return getValues() == null ? 0 : getValues().size();
    }

    @Override
    public int length() {
        FormatCode formatCode = formatCode();
        int bodyLength = calculateItemBodyLength(formatCode, getValues().size());
        return header().length() + bodyLength;
    }

    @Override
    public byte[] toBytes() {
        if (data != null) {
            return data;
        }
        ByteBuffer buffer = ByteBuffer.allocate(length());
        buffer.put(header().toBytes());
        getValues().forEach(v -> writeTo(buffer, v));
        data = buffer.array();
        return data;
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
    public FormatCode formatCode() {
        return this.header.getFormatByte().getFormatCode();
    }

    @Override
    public ByteBuffer writeTo(ByteBuffer buffer) {
        buffer.put(toBytes());
        return buffer;
    }

    @Override
    public List<T> getValues() {
        return values;
    }
}
