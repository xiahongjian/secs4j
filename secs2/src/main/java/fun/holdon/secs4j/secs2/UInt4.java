package fun.holdon.secs4j.secs2;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class UInt4 extends AbstractItem<Long> {
    public UInt4() {
        super(FormatCode.UINT4);
    }

    public UInt4(byte[] bytes) {
        super(bytes);
    }

    public UInt4(List<Long> values) {
        super(FormatCode.UINT4, values);
    }

    public UInt4(long... values) {
        super(
                FormatCode.UINT4,
                values == null
                        ? Collections.emptyList()
                        : Arrays.stream(values).boxed().collect(Collectors.toList())
        );
    }

    @Override
    public List<Long> readFrom(ByteBuffer buffer) {
        List<Long> values = new ArrayList<>();
        byte[] bytes = new byte[4];
        while (buffer.hasRemaining()) {
            buffer.get(bytes);
            long v = bytes[0] << 24;
            v |= bytes[1] << 16;
            v |= bytes[2] << 8;
            v |= bytes[3];
            values.add(v);
        }
        return values;
    }

    @Override
    public void writeTo(ByteBuffer buffer, Long value) {
        buffer.put((byte) (value >> 24 & 0xff));
        buffer.put((byte) (value >> 16 & 0xff));
        buffer.put((byte) (value >> 8 & 0xff));
        buffer.put((byte) (value & 0xff));
    }
}
