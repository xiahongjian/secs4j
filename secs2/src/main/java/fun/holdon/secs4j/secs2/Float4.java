package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.AbstractItem;
import fun.holdon.secs4j.secs2.base.FormatCode;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class Float4 extends AbstractItem<Float> {
    public Float4() {
        super(FormatCode.FLOAT4);
    }

    public Float4(byte[] bytes) {
        super(FormatCode.FLOAT4, bytes);
    }

    public Float4(Float... values) {
        super(FormatCode.FLOAT4, values);
    }

    public Float4(List<Float> values) {
        super(FormatCode.FLOAT4, values);
    }

    @Override
    protected Float readValueFrom(ByteBuffer buffer) {
        return buffer.getFloat();
    }

    @Override
    public void writeTo(ByteBuffer buffer, Float value) {
        buffer.putFloat(value);
    }
}
