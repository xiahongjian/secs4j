package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.exception.ItemBodyLengthOutOfRangeException;

import java.nio.ByteBuffer;
import java.util.*;
import java.util.stream.Collectors;

public class ItemList extends AbstractItem<Item<?>> {

    public ItemList(List<Item<?>> values) {
        super(FormatCode.LIST);
        assertItemCount(values);
        this.values = values == null ? Collections.emptyList() : values;
    }

    public ItemList(Item<?>... items) {
        super(FormatCode.LIST);
        List<Item<?>> list = items == null || items.length == 0
                ? Collections.emptyList()
                : Arrays.stream(items).collect(Collectors.toList());
        assertItemCount(list);
        this.values = list;
    }

    private void assertItemCount(List<Item<?>> values) {
        if (values != null && values.size() > ITEM_BODY_MAX_LENGTH) {
            throw new ItemBodyLengthOutOfRangeException("The count of element in item list should be less than " + ITEM_BODY_MAX_LENGTH);
        }
    }

    @Override
    public List<Item<?>> readFrom(ByteBuffer buffer) {
        byte formatByte = buffer.get();
        FormatCode formatCode = FormatCode.fromFormatByte(formatByte);
        byte numberOfLengthByte = (byte) (formatByte & 0x03);
        // TODO

        return Collections.emptyList();
    }

    @Override
    public void writeTo(ByteBuffer buffer, Item<?> value) {
        if (value != null) {
            buffer.put(value.toBytes());
        }
    }
}
