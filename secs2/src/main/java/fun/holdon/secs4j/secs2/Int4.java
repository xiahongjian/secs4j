package fun.holdon.secs4j.secs2;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class Int4 extends AbstractItem<Integer> {
    public Int4() {
        super(FormatCode.INT4);
    }

    public Int4(byte[] bytes) {
        super(bytes);
    }

    public Int4(List<Integer> values) {
        super(FormatCode.INT4, values);
    }

    public Int4(Integer... values) {
        super(FormatCode.INT4, values);
    }


    @Override
    public List<Integer> readFrom(ByteBuffer buffer) {
        List<Integer> values = new ArrayList<>();
        while (buffer.hasRemaining()) {
            values.add(buffer.getInt());
        }
        return values;
    }

    @Override
    public void writeTo(ByteBuffer buffer, Integer value) {
        buffer.putInt(value);
    }
}
