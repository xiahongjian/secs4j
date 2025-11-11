package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.AbstractItem;
import fun.holdon.secs4j.secs2.base.FormatCode;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class Int4 extends AbstractItem<Integer> {
    public Int4() {
        super(FormatCode.INT4);
    }

    public Int4(byte[] bytes) {
        super(FormatCode.INT4, bytes);
    }

    public Int4(List<Integer> values) {
        super(FormatCode.INT4, values);
    }

    public Int4(Integer... values) {
        super(FormatCode.INT4, values);
    }

    @Override
    protected Integer readValueFrom(ByteBuffer buffer) {
        return buffer.getInt();
    }

    @Override
    public void writeTo(ByteBuffer buffer, Integer value) {
        buffer.putInt(value);
    }
}
