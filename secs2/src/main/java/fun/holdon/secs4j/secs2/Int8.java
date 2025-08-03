package fun.holdon.secs4j.secs2;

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
        super(bytes);
    }

    @Override
    public List<Long> readFrom(ByteBuffer buffer) {
        List<Long> values = new ArrayList<>();
        while (buffer.remaining() > 0) {
            values.add(buffer.getLong());
        }
        return values;
    }

    @Override
    public void writeTo(ByteBuffer buffer, Long value) {
        buffer.putLong(Objects.requireNonNull(value));
    }


}
