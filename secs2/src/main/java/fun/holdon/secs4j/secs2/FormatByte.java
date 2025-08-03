package fun.holdon.secs4j.secs2;

import java.nio.ByteBuffer;

public class FormatByte implements WriteToByteBufferAbility {
    private byte value;

    public FormatByte(byte value) {
        this.value = value;
    }

    public FormatByte(FormatCode formatCode, byte numberOfLengthBytes) {
        if (numberOfLengthBytes < 0 || numberOfLengthBytes > 3) {
            throw new IllegalArgumentException("The number of length bytes must be between 0 and 3");
        }
        this.value = (byte) (formatCode.getValue() | numberOfLengthBytes);
    }

    private FormatCode parseFormatCode(byte value) {
        // 0000 0111
        byte v = (byte) (value & 0xf8);
        for (FormatCode formatCode : FormatCode.values()) {
            if (v == formatCode.getValue()) {
                return formatCode;
            }
        }
        return null;
    }

    private byte parseNumberOfLengthBytes(byte value) {
        return (byte) (value & 0x07);
    }

    public FormatCode getFormatCode() {
        return parseFormatCode(value);
    }

    public byte getNumberOfLengthBytes() {
        return parseNumberOfLengthBytes(value);
    }

    @Override
    public ByteBuffer writeTo(ByteBuffer buffer) {
        buffer.put(value);
        return buffer;
    }

    public byte getValue() {
        return value;
    }
}
