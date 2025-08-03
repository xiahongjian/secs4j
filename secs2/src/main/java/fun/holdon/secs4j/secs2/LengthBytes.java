package fun.holdon.secs4j.secs2;

import java.nio.ByteBuffer;

public class LengthBytes implements ToBytesAbility, WriteToByteBufferAbility {
    public static final int MAX_LENGTH_BYTES = 0xffffff;
    private int itemBodyLength;

    public LengthBytes(byte[] lengthBytes) {
        if (lengthBytes == null || lengthBytes.length == 0) {
            this.itemBodyLength = 0;
            return;
        }

        int v = 0;
        for (int i = 0; i < lengthBytes.length; i++) {
            v |= lengthBytes[i] << (8 * (lengthBytes.length - i - 1));
        }
        if (v > MAX_LENGTH_BYTES) {
            throw new IllegalArgumentException("item body byte length should be less than " + MAX_LENGTH_BYTES);
        }
        if (v < 0) {
            throw new IllegalArgumentException("item body byte length should be a positive integer");
        }
        this.itemBodyLength = v;
    }

    public LengthBytes(int itemBodyLength) {
        if (itemBodyLength > MAX_LENGTH_BYTES) {
            throw new IllegalArgumentException("item body byte length should be less than " + MAX_LENGTH_BYTES);
        }
        if (itemBodyLength < 0) {
            throw new IllegalArgumentException("item body byte length should not be negative");
        }
        this.itemBodyLength = itemBodyLength;
    }

    private byte getNumberOfLengthByte() {
        if (itemBodyLength > 0x00ffff) {
            return 3;
        } else if (itemBodyLength > 0x0000ff) {
            return 2;
        } else if (itemBodyLength > 0) {
            return 1;
        } else {
            return 0;
        }
    }

    public int getItemBodyLength() {
        return itemBodyLength;
    }

    @Override
    public byte[] toBytes() {
        if (itemBodyLength == 0) {
            return new byte[0];
        }
        byte[] bytes = new byte[getNumberOfLengthByte()];
        int v = 0;
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) ((itemBodyLength >> (bytes.length - i - 1) * 8) & 0xff);
        }
        return bytes;
    }

    @Override
    public ByteBuffer writeTo(ByteBuffer buffer) {
        buffer.put(toBytes());
        return buffer;
    }
}
