package fun.holdon.secs4j.secs2.test;

import fun.holdon.secs4j.secs2.base.FormatByte;
import fun.holdon.secs4j.secs2.base.FormatCode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class FormatByteTests {

    @Test
    public void getFormatCode_should_work() {
        FormatByte formatByte = new FormatByte(FormatCode.ASCII, (byte) 0);
        assertEquals(FormatCode.ASCII, formatByte.getFormatCode());
        assertEquals(0, formatByte.getNumberOfLengthBytes());

        formatByte = new FormatByte(FormatCode.ASCII, (byte) 1);
        assertEquals(1, formatByte.getNumberOfLengthBytes());

        formatByte = new FormatByte(FormatCode.LIST, (byte) 2);
        assertEquals(FormatCode.LIST, formatByte.getFormatCode());
        assertEquals(2, formatByte.getNumberOfLengthBytes());
    }

    @Test
    public void toBytes_should_work() {
        FormatByte formatByte = new FormatByte(FormatCode.ASCII, (byte) 0);
        byte b = formatByte.getValue();
        assertEquals(formatByte.getFormatCode().getValue(), b);

        formatByte = new FormatByte(FormatCode.LIST, (byte) 1);
        b = formatByte.getValue();
        assertEquals(formatByte.getFormatCode().getValue() | 1, b);
    }
}
