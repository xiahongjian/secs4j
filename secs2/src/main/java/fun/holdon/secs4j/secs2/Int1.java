package fun.holdon.secs4j.secs2;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Int1 extends AbstractItem<Byte> {
    public Int1() {
        super(FormatCode.INT1);
    }

    public Int1(byte[] bytes) {
        super(bytes);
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
    public List<Byte> readFrom(ByteBuffer buffer) {
        List<Byte> values = new ArrayList<>();
        while (buffer.hasRemaining()) {
            values.add(buffer.get());
        }
        return values;
    }

    @Override
    public void writeTo(ByteBuffer buffer, Byte value) {
        buffer.put(value);
    }
}
