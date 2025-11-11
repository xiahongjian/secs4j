package fun.holdon.secs4j.secs2.base;

import fun.holdon.secs4j.secs2.utils.NumberUtils;

import java.nio.ByteBuffer;

public class LengthBytes implements ToBytesAbility, WriteToByteBufferAbility {
    public static final int MAX_LENGTH_BYTES = 0xffffff;
    private byte[] value;

    public LengthBytes(byte[] lengthBytes) {
        if (lengthBytes == null || lengthBytes.length == 0) {
            this.value = new byte[0];
            return;
        }

        int v = NumberUtils.bytesToInt(lengthBytes);
        if (v > MAX_LENGTH_BYTES) {
            throw new IllegalArgumentException("item body byte length should be less than " + MAX_LENGTH_BYTES);
        }
        if (v < 0) {
            throw new IllegalArgumentException("item body byte length should be a positive integer");
        }
        this.value = lengthBytes;
    }

    public LengthBytes(int itemBodyLength) {
        if (itemBodyLength > MAX_LENGTH_BYTES) {
            throw new IllegalArgumentException("item body byte length should be less than " + MAX_LENGTH_BYTES);
        }
        if (itemBodyLength < 0) {
            throw new IllegalArgumentException("item body byte length should not be negative");
        }
        this.value = NumberUtils.numberToBytes(itemBodyLength);
    }


    public int getItemBodyLength() {
        return NumberUtils.bytesToInt(value);
    }

    @Override
    public byte[] toBytes() {
        return value;
    }

    @Override
    public ByteBuffer writeTo(ByteBuffer buffer) {
        buffer.put(toBytes());
        return buffer;
    }
}
