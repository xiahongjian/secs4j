package fun.holdon.secs4j.secs2;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.*;
import java.util.stream.Collectors;

public class UInt8 extends AbstractItem<BigInteger> {
    public UInt8() {
        super(FormatCode.UINT8);
    }

    public UInt8(List<BigInteger> values) {
        super(FormatCode.UINT8, values);
    }

    public UInt8(BigInteger... values) {
        super(
                FormatCode.UINT8,
                values == null
                        ? Collections.emptyList()
                        : Arrays.stream(values).collect(Collectors.toList())
        );
    }

    public UInt8(byte[] bytes) {
        super(bytes);
    }

    @Override
    public List<BigInteger> readFrom(ByteBuffer buffer) {
        List<BigInteger> values = new ArrayList<>();
        byte[] bytes = new byte[8];
        while (buffer.remaining() > 0) {
            buffer.get(bytes);
            BigInteger value = new BigInteger(1, bytes);
            values.add(value);
        }
        return values;
    }

    @Override
    public void writeTo(ByteBuffer buffer, BigInteger value) {
        buffer.putLong(Objects.requireNonNull(value).longValue());
    }
}
