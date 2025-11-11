package fun.holdon.secs4j.secs2.test.utils;

import fun.holdon.secs4j.secs2.utils.NumberUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumberUtilsTests {
    @Test
    public void bytes2int_should_work() {
        byte[] bytes = new byte[] { 0x1 };
        int r = NumberUtils.bytesToInt(bytes);
        assertEquals(1, r);

        bytes = new byte[] {(byte) 0x00, 0x01};
        r = NumberUtils.bytesToInt(bytes);
        assertEquals(256, r);

        byte[] finalBytes = new byte[] { 0x00, 0x01, 0x02, 0x03, 0x04, 0x05, 0x06, 0x07 };
        Assertions.assertThrows(IllegalArgumentException.class, () -> NumberUtils.bytesToInt(finalBytes));
    }

    @Test
    public void numberOfByte_should_work() {
        int v = 0x10;
        assertEquals(1, NumberUtils.numberOfByte(v));
        v = 0x1000;
        assertEquals(2, NumberUtils.numberOfByte(v));
        v = 0x331100;
        assertEquals(3, NumberUtils.numberOfByte(v));
        v = 0x01000000;
        assertEquals(4, NumberUtils.numberOfByte(v));
    }

    @Test
    public void int2bytes_should_work() {
        int i = 0x1020;
        byte[] result = NumberUtils.numberToBytes(i);
        assertEquals(2, result.length);
        assertEquals(0x20, result[0]);
        assertEquals(0x10, result[1]);
    }
}
