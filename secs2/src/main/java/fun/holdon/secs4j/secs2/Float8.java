package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.AbstractItem;
import fun.holdon.secs4j.secs2.base.FormatCode;

import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;

public class Float8 extends AbstractItem<Double> {
    public Float8() {
        super(FormatCode.FLOAT8);
    }

    public Float8(byte[] bytes) {
        super(FormatCode.FLOAT8, bytes);
    }

    public Float8(Double... values) {
        super(FormatCode.FLOAT8, values);
    }

    public Float8(List<Double> values) {
        super(FormatCode.FLOAT8, values);
    }

    @Override
    protected Double readValueFrom(ByteBuffer buffer) {
        return buffer.getDouble();
    }

    @Override
    public void writeTo(ByteBuffer buffer, Double value) {
        buffer.putDouble(Objects.requireNonNull(value));
    }
}
