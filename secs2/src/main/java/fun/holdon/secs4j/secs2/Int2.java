package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.AbstractItem;
import fun.holdon.secs4j.secs2.base.FormatCode;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Int2 extends AbstractItem<Short> {
    public Int2() {
        super(FormatCode.INT2);
    }

    public Int2(byte[] bytes) {
        super(FormatCode.INT2, bytes);
    }

    public Int2(List<Short> values) {
        super(FormatCode.INT2, values);
    }

    public Int2(Short... values) {
        super(FormatCode.INT2, values);
    }

    public Int2(Integer... values) {
        super(
                FormatCode.INT2,
                values == null
                        ? Collections.emptyList()
                        : Arrays.stream(values).map(Integer::shortValue).collect(Collectors.toList())
        );
    }

    @Override
    protected Short readValueFrom(ByteBuffer buffer) {
        return buffer.getShort();
    }

    @Override
    public void writeTo(ByteBuffer buffer, Short value) {
        buffer.putShort(value);
    }
}
