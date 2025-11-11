package fun.holdon.secs4j.secs2.utils;

import java.util.Objects;

public class NumberUtils {
    public static int bytesToInt(byte[] bytes) {
        Objects.requireNonNull(bytes);
        if (bytes.length > 4) {
            throw new IllegalArgumentException("The length of byte array should be less than 4");
        }
        int r = 0;
        for (int i = 0; i < bytes.length; i++) {
            r |= (bytes[i] & 0xff) << (8 * i);
        }
        return r;
    }

    /**
     * 计算给定int值需要最少多少个字节能存储
     * @param v 需要计算的值
     * @return 最少存储给定值的字节数
     */
    public static int numberOfByte(int v) {
        int valBits = (Integer.SIZE - Integer.numberOfLeadingZeros(v));
        return valBits / 8 + (valBits % 8 == 0 ? 0 : 1);
    }


    /**
     * 用最少的字节存储给定的int值，返回对应的字节数组
     * @param v
     * @return
     */
    public static byte[] numberToBytes(int v) {
        int len = numberOfByte(v);
        byte[] bytes = new byte[len];
        for (int i = 0; i < len; i++) {
            bytes[i] = (byte) ((v >> (8 * i)) & 0xff);
        }
        return bytes;
    }
}
