package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.AbstractItem;
import fun.holdon.secs4j.secs2.base.FormatCode;

import java.nio.ByteBuffer;
import java.util.*;
import java.util.stream.Collectors;

public class Int8 extends AbstractItem<Long> {

    public Int8() {
        super(FormatCode.INT8);
    }

    public Int8(List<Long> values) {
        super(FormatCode.INT8, values);
    }

    public Int8(long... values) {
        super(
                FormatCode.INT8,
                values == null
                        ? Collections.emptyList()
                        : Arrays.stream(values).boxed().collect(Collectors.toList())
        );
    }

    public Int8(byte[] bytes) {
        super(FormatCode.INT8, bytes);
    }

    @Override
    protected Long readValueFrom(ByteBuffer buffer) {
        return buffer.getLong();
    }

    @Override
    public void writeTo(ByteBuffer buffer, Long value) {
        buffer.putLong(Objects.requireNonNull(value));
    }


}
