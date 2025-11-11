package fun.holdon.secs4j.secs2.test;

import fun.holdon.secs4j.secs2.base.FormatCode;
import fun.holdon.secs4j.secs2.base.ItemHeader;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ItemHeaderTests {

    @Test
    public void getFormatByte_and_getLengthBytes_should_work() {
        ItemHeader itemHeader = new ItemHeader(new byte[]{0x00});

        assertEquals(FormatCode.LIST, itemHeader.getFormatByte().getFormatCode());
        assertEquals(0, itemHeader.getFormatByte().getNumberOfLengthBytes());
        assertEquals(0, itemHeader.getLengthBytes().getItemBodyLength());

        itemHeader = new ItemHeader(new byte[]{0x01, 0x01});
        assertEquals(FormatCode.LIST, itemHeader.getFormatByte().getFormatCode());
        assertEquals(1, itemHeader.getFormatByte().getNumberOfLengthBytes());
        assertEquals(1, itemHeader.getLengthBytes().getItemBodyLength());

        itemHeader = new ItemHeader(new byte[]{0x02, 0x01, 0x00});
        assertEquals(FormatCode.LIST, itemHeader.getFormatByte().getFormatCode());
        assertEquals(2, itemHeader.getFormatByte().getNumberOfLengthBytes());
        assertEquals(0x0100, itemHeader.getLengthBytes().getItemBodyLength());

        itemHeader = new ItemHeader(new byte[]{0x21, 0x01});
        assertEquals(FormatCode.BINARY, itemHeader.getFormatByte().getFormatCode());
        assertEquals(1, itemHeader.getFormatByte().getNumberOfLengthBytes());
        assertEquals(1, itemHeader.getLengthBytes().getItemBodyLength());
    }
}