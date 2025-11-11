package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.AbstractItem;
import fun.holdon.secs4j.secs2.base.FormatCode;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Binary extends AbstractItem<Byte> {
    public Binary() {
        super(FormatCode.BINARY);
    }

    public Binary(byte... bytes) {
        super(FormatCode.BINARY, bytes);
    }

    public Binary(List<Byte> bytes) {
        super(FormatCode.BINARY, bytes);
    }

    public Binary(Integer... bytes) {
        super(
                FormatCode.BINARY,
                bytes == null
                        ? Collections.emptyList()
                        : Arrays.stream(bytes).map(Integer::byteValue).collect(Collectors.toList())
        );
    }

    @Override
    protected Byte readValueFrom(ByteBuffer buffer) {
        return buffer.get();
    }

    @Override
    public void writeTo(ByteBuffer buffer, Byte value) {
        buffer.put(value);
    }
}
