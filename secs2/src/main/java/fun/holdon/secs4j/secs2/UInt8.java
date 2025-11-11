package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.AbstractItem;
import fun.holdon.secs4j.secs2.base.FormatCode;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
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
        super(FormatCode.UINT8, bytes);
    }

    @Override
    protected BigInteger readValueFrom(ByteBuffer buffer) {
        byte[] bytes = new byte[8];
        buffer.get(bytes);
        return new BigInteger(1, bytes);
    }

    @Override
    public void writeTo(ByteBuffer buffer, BigInteger value) {
        buffer.putLong(Objects.requireNonNull(value).longValue());
    }
}
