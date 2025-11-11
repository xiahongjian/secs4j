package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.AbstractItem;
import fun.holdon.secs4j.secs2.base.FormatCode;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Int1 extends AbstractItem<Byte> {
    public Int1() {
        super(FormatCode.INT1);
    }

    public Int1(byte[] bytes) {
        super(FormatCode.INT1, bytes);
    }

    public Int1(List<Byte> values) {
        super(
                FormatCode.INT1,
                values
        );
    }

    public Int1(Byte... values) {
        super(FormatCode.INT1, values);
    }

    public Int1(Integer... values) {
        super(
                FormatCode.INT1,
                values == null
                        ? Collections.emptyList()
                        : Arrays.stream(values).map(Integer::byteValue).collect(Collectors.toList())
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
