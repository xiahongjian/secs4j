package fun.holdon.secs4j.secs2.test;

import fun.holdon.secs4j.secs2.base.LengthBytes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class LengthBytesTests {

    @Test
    public void toBytes_should_work() {
        LengthBytes lengthBytes = new LengthBytes(3);

        byte[] bytes = lengthBytes.toBytes();
        Assertions.assertEquals(1, bytes.length);
        Assertions.assertEquals(3, bytes[0]);
    }

    @Test
    public void getItemBodyLength_should_work() {
        LengthBytes lengthBytes = new LengthBytes(3);
        Assertions.assertEquals(3, lengthBytes.getItemBodyLength());
    }

    @Test
    public void constructor_should_check_param() {
        assertThrows(IllegalArgumentException.class, () -> new LengthBytes(-1));
        assertThrows(IllegalArgumentException.class, () -> new LengthBytes(0x01000000));
        assertThrows(IllegalArgumentException.class, () -> new LengthBytes(0x02000000));
    }
}
