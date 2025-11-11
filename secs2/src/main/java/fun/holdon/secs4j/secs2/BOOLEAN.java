package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.AbstractItem;
import fun.holdon.secs4j.secs2.base.FormatCode;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BOOLEAN extends AbstractItem<Boolean> {
    public BOOLEAN() {
        super(FormatCode.BOOLEAN);
    }

    public BOOLEAN(byte[] bytes) {
        super(FormatCode.BOOLEAN, bytes);
    }

    public BOOLEAN(Boolean... values) {
        super(FormatCode.BOOLEAN, values);
    }

    public BOOLEAN(List<Boolean> values) {
        super(FormatCode.BOOLEAN, values);
    }

    @Override
    protected Boolean readValueFrom(ByteBuffer buffer) {
        return buffer.get() != 0;
    }

    @Override
    public void writeTo(ByteBuffer buffer, Boolean value) {

    }
}
