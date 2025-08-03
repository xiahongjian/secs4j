package fun.holdon.secs4j.secs2;

import java.nio.ByteBuffer;

public class ItemBody implements ToBytesAbility, WriteToByteBufferAbility {
    private byte[] bytes;

    public ItemBody(byte[] bytes) {
        this.bytes = bytes == null ? new byte[0] : bytes;
    }

    @Override
    public byte[] toBytes() {
        return bytes;
    }

    public int getLength() {
        return bytes.length;
    }

    @Override
    public ByteBuffer writeTo(ByteBuffer buffer) {
        buffer.put(bytes);
        return buffer;
    }
}
