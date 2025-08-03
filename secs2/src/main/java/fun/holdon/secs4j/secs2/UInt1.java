package fun.holdon.secs4j.secs2;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class UInt1 extends AbstractItem<Short> {
    public UInt1() {
        super(FormatCode.UINT1);
    }

    public UInt1(byte[] bytes) {
        super(bytes);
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
    public List<Short> readFrom(ByteBuffer buffer) {
        List<Short> values = new ArrayList<>();
        while (buffer.hasRemaining()) {
            byte b = buffer.get();
            values.add((short) (b & 0xFF));
        }
        return values;
    }

    @Override
    public void writeTo(ByteBuffer buffer, Short value) {
        buffer.put((byte) (value & 0xff));
    }

    public static void main(String[] args) {
        BigInteger bigInteger = new BigInteger(new byte[]{(byte) 0xff});
        System.out.println(bigInteger.byteValue());
    }


}
