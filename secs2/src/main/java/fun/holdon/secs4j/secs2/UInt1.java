package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.AbstractItem;
import fun.holdon.secs4j.secs2.base.FormatCode;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class UInt1 extends AbstractItem<Short> {

    public UInt1(byte[] bytes) {
        super(FormatCode.UINT1, bytes);
    }

    public UInt1(List<Short> values) {
        super(FormatCode.UINT1, values);
    }

    public UInt1(Short... values) {
        super(FormatCode.UINT1, values);
    }

    public UInt1(Integer... values) {
        super(
                FormatCode.UINT1,
                values == null
                        ? Collections.emptyList()
                        : Arrays.stream(values).map(Integer::shortValue).collect(Collectors.toList())
        );
    }

    @Override
    protected Short readValueFrom(ByteBuffer buffer) {
        return (short) (buffer.get() & 0xFF);
    }

    @Override
    public void writeTo(ByteBuffer buffer, Short value) {
        buffer.put((byte) (value & 0xff));
    }
}
