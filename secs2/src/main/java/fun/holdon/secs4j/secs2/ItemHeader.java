package fun.holdon.secs4j.secs2;

import lombok.Getter;

import java.nio.ByteBuffer;
import java.util.Arrays;

@Getter
public class ItemHeader implements ToBytesAbility, WriteToByteBufferAbility {
    private FormatByte formatByte;
    private LengthBytes lengthBytes;

    public ItemHeader(FormatByte formatByte, LengthBytes lengthBytes) {
        this.formatByte = formatByte;
        this.lengthBytes = lengthBytes;
    }

    public ItemHeader(byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            throw new IllegalArgumentException();
        }
        this.formatByte = new FormatByte(bytes[0]);
        if (formatByte.getNumberOfLengthBytes() == 0) {
            this.lengthBytes = new LengthBytes(0);
            return;
        }
        // 校验format byte中length bytes的长度与提供的参数中的数据是否匹配
        if (this.formatByte.getNumberOfLengthBytes() + 1 > bytes.length) {
            throw new IllegalArgumentException("The number of length bytes in the format byte doesn't match the provided parameter");
        }
        this.lengthBytes = new LengthBytes(Arrays.copyOfRange(bytes, 1, this.formatByte.getNumberOfLengthBytes() + 1));
    }

    public ItemHeader(FormatCode formatCode, int itemBodyLength) {
        this.formatByte = new FormatByte(formatCode, getNumberOfLengthByte(itemBodyLength));
        this.lengthBytes = new LengthBytes(itemBodyLength);
    }

    public ItemHeader(ByteBuffer buffer) {
        if (buffer == null || buffer.remaining() == 0) {
            throw new IllegalArgumentException();
        }
        // 读取format byte
        this.formatByte = new FormatByte(buffer.get());
        if (this.formatByte.getNumberOfLengthBytes() > buffer.remaining()) {
            throw new IllegalArgumentException("The number of length bytes in the format byte doesn't match the provided parameter");
        }
        byte[] lengthBytes = new byte[this.formatByte.getNumberOfLengthBytes()];
        buffer.get(lengthBytes);
        this.lengthBytes = new LengthBytes(lengthBytes);
    }

    /**
     * 根据item body长度值获取no. of length bytes的值
     * @param itemBodyLength
     * @return
     */
    private byte getNumberOfLengthByte(int itemBodyLength) {
        if (itemBodyLength > 0xffffff) {
            throw new IllegalArgumentException("item body byte length should be less than 0xffffff");
        }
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

    @Override
    public byte[] toBytes() {
        byte b = formatByte.getValue();
        byte[] lengthBytes = this.lengthBytes.toBytes();
        byte[] bytes = new byte[1 + lengthBytes.length];
        bytes[0] = b;
        System.arraycopy(lengthBytes, 0, bytes, 1, lengthBytes.length);
        return bytes;
    }

    @Override
    public ByteBuffer writeTo(ByteBuffer buffer) {
        buffer.put(toBytes());
        return buffer;
    }

    public int getItemBodyLength() {
        return lengthBytes.getItemBodyLength();
    }
}
