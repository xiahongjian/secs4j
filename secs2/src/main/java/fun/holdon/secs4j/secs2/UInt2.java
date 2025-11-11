package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.AbstractItem;
import fun.holdon.secs4j.secs2.base.FormatCode;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UInt2 extends AbstractItem<Integer> {
    public UInt2() {
        super(FormatCode.UINT2);
    }

    public UInt2(byte[] bytes) {
        super(FormatCode.UINT2, bytes);
    }

    public UInt2(List<Integer> values) {
        super(FormatCode.UINT2, values);
    }

    public UInt2(Integer... values) {
        super(FormatCode.UINT2, values);
    }

    @Override
    protected Integer readValueFrom(ByteBuffer buffer) {
        byte[] bytes = new byte[2];
        buffer.get(bytes);
        int v = bytes[0] << 8;
        v |= bytes[1];
        return v;
    }

    @Override
    public void writeTo(ByteBuffer buffer, Integer value) {
        buffer.put((byte) (value >> 8 & 0xff));
        buffer.put((byte) (value & 0xff));
    }
}
