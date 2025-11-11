package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.AbstractItem;
import fun.holdon.secs4j.secs2.base.FormatByte;
import fun.holdon.secs4j.secs2.base.FormatCode;
import fun.holdon.secs4j.secs2.exception.Secs2ItemBodyLengthOutOfRangeException;

import javax.naming.OperationNotSupportedException;
import java.nio.ByteBuffer;
import java.util.*;
import java.util.stream.Collectors;

public class LIST extends AbstractItem<Item<?>> {

    public LIST(List<Item<?>> values) {
        super(FormatCode.LIST, values);
        assertItemCount(this.values);
    }

    public LIST(Item<?>... items) {
        super(FormatCode.LIST, items);
        assertItemCount(this.values);
    }

    private void assertItemCount(List<Item<?>> values) {
        if (values != null && values.size() > ITEM_BODY_MAX_LENGTH) {
            throw new Secs2ItemBodyLengthOutOfRangeException("The count of element in item list should be less than " + ITEM_BODY_MAX_LENGTH);
        }
    }

    @Override
    public int length() {
        int result = header().length();
        for (Item<?> value : getValues()) {
            result += value.length();
        }
        return result;
    }

    @Override
    protected Item<?> readValueFrom(ByteBuffer buffer) {
        throw new UnsupportedOperationException("LIST not implemented yet");
    }

    @Override
    public void writeTo(ByteBuffer buffer, Item<?> value) {
        if (value != null) {
            buffer.put(value.toBytes());
        }
    }
}
