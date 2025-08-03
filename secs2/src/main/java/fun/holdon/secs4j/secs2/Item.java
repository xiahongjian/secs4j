package fun.holdon.secs4j.secs2;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.List;

public interface Item<T extends Serializable> extends Serializable, Iterable<T>, ToBytesAbility, WriteToByteBufferAbility {
    FormatCode getFormatCode();

    /**
     * 获取item body占用的字节数
     * @return item body占用的字节数
     */
    int getBodyLength();

    boolean isEmpty();

    List<T> getValues();

    /**
     * 从byteBuffer中读取Item body中的值
     *
     * @param buffer 存储了消息item body的byte buffer
     * @return item body中的值
     */
    List<T> readFrom(ByteBuffer buffer);

    /**
     * 将值写入给定的byteBuffer中
     *
     * @param buffer 用于存储要写入值的byteBuffer
     * @param value  需要写入byteBuffer的值
     */
    void writeTo(ByteBuffer buffer, T value);

//    static Item<?> parseFromBytes(byte[] bytes) {
//        Objects.requireNonNull(bytes);
//    }
}
