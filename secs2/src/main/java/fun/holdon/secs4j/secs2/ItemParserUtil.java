package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.FormatCode;
import fun.holdon.secs4j.secs2.base.ItemHeader;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class ItemParserUtil {

    public static Item<?> parseItem(ByteBuffer buffer) {
        ItemHeader itemHeader = new ItemHeader(buffer);
        FormatCode formatCode = itemHeader.getFormatByte().getFormatCode();
        int size = itemHeader.getItemBodyLength();
        if (formatCode != FormatCode.LIST) {
            byte[] body = new byte[size];
            buffer.get(body);
            return ItemFactory.newItem(formatCode, body);
        } else {
            List<Item<?>> items = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                items.add(parseItem(buffer));
            }
            return new LIST(items);
        }
    }

    public static Item<?> parseItem(byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            throw new IllegalArgumentException("bytes is null or empty");
        }
        ByteBuffer buffer = ByteBuffer.wrap(bytes);
        return parseItem(buffer);
    }

}
