package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.*;
import fun.holdon.secs4j.secs2.exception.Secs2TypeCastException;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.List;

public interface Item<T extends Serializable> extends Iterable<T>, Serializable, ToBytesAbility, WriteToByteBufferAbility {
    /**
     * 获取item header
     * @return item header
     */
    ItemHeader header();

    /**
     * 返回body中是否包含元素
     */
    boolean isEmpty();

    /**
     * 返回元素数量
     */
    int size();

    /**
     * 获取item body中的值
     * @return
     */
    List<T> getValues();

    /**
     * 返回format code
     */
    FormatCode formatCode();

    /**
     * 获取此对象转换成secs2报文后字节长度
     * @return
     */
    int length();

    /**
     * 将值写入给定的byteBuffer中
     *
     * @param buffer 用于存储要写入值的byteBuffer
     * @param value  需要写入byteBuffer的值
     */
    void writeTo(ByteBuffer buffer, T value);


    default boolean isInt1() {
        return formatCode() == FormatCode.INT1;
    }

    default boolean isInt2() {
        return formatCode() == FormatCode.INT2;
    }

    default boolean isInt4() {
        return formatCode() == FormatCode.INT4;
    }

    default boolean isInt8() {
        return formatCode() == FormatCode.INT8;
    }

    default boolean isUInt1() {
        return formatCode() == FormatCode.UINT1;
    }

    default boolean isUInt2() {
        return formatCode() == FormatCode.UINT2;
    }

    default boolean isUInt4() {
        return formatCode() == FormatCode.UINT4;
    }

    default boolean isUInt8() {
        return formatCode() == FormatCode.UINT8;
    }

    default boolean isFloat4() {
        return formatCode() == FormatCode.FLOAT4;
    }

    default boolean isFloat8() {
        return formatCode() == FormatCode.FLOAT8;
    }

    default boolean isBinary() {
        return formatCode() == FormatCode.BINARY;
    }

    default boolean isBOOLEAN() {
        return formatCode() == FormatCode.BOOLEAN;
    }

    default boolean isAscii() {
        return formatCode() == FormatCode.ASCII;
    }

    default boolean isJis8() {
        return formatCode() == FormatCode.JIS8;
    }

    default boolean isUnicode() {
        return formatCode() == FormatCode.UNICODE;
    }

    default boolean isLIST() {
        return formatCode() == FormatCode.LIST;
    }

    default Int1 asInt1() throws Secs2TypeCastException {
        if (!isInt1()) {
            throw new Secs2TypeCastException("cannot cast to Int1, actual is " + formatCode().name());
        }
        return (Int1) this;
    }

    default Int2 asInt2() throws Secs2TypeCastException {
        if (!isInt2()) {
            throw new Secs2TypeCastException("cannot cast to Int2, actual is " + formatCode().name());
        }
        return (Int2) this;
    }

    default Int4 asInt4() throws Secs2TypeCastException {
        if (!isInt4()) {
            throw new Secs2TypeCastException("cannot cast to Int4, actual is " + formatCode().name());
        }
        return (Int4) this;
    }

    default Int8 asInt8() throws Secs2TypeCastException {
        if (!isInt8()) {
            throw new Secs2TypeCastException("cannot cast to Int8, actual is " + formatCode().name());
        }
        return (Int8) this;
    }

    default UInt1 asUInt1() throws Secs2TypeCastException {
        if (!isUInt1()) {
            throw new Secs2TypeCastException("cannot cast to UInt1, actual is " + formatCode().name());
        }
        return (UInt1) this;
    }

    default UInt2 asUInt2() throws Secs2TypeCastException {
        if (!isUInt2()) {
            throw new Secs2TypeCastException("cannot cast to UInt2, actual is " + formatCode().name());
        }
        return (UInt2) this;
    }

    default UInt4 asUInt4() throws Secs2TypeCastException {
        if (!isUInt4()) {
            throw new Secs2TypeCastException("cannot cast to UInt4, actual is " + formatCode().name());
        }
        return (UInt4) this;
    }

    default UInt8 asUInt8() throws Secs2TypeCastException {
        if (!isUInt8()) {
            throw new Secs2TypeCastException("cannot cast to UInt8, actual is " + formatCode().name());
        }
        return (UInt8) this;
    }

    default Float4 asFloat4() throws Secs2TypeCastException {
        if (!isFloat4()) {
            throw new Secs2TypeCastException("cannot cast to Float4, actual is " + formatCode().name());
        }
        return (Float4) this;
    }

    default Float8 asFloat8() throws Secs2TypeCastException {
        if (!isFloat8()) {
            throw new Secs2TypeCastException("cannot cast to Float8, actual is " + formatCode().name());
        }
        return (Float8) this;
    }

    default BOOLEAN asBOOLEAN() throws Secs2TypeCastException {
        if (!isBOOLEAN()) {
            throw new Secs2TypeCastException("cannot cast to BOOLEAN, actual is " + formatCode().name());
        }
        return (BOOLEAN) this;
    }

    default Binary asBinary() throws Secs2TypeCastException {
        if (!isBinary()) {
            throw new Secs2TypeCastException("cannot cast to Binary, actual is " + formatCode().name());
        }
        return (Binary) this;
    }

    default Ascii asAscii() throws Secs2TypeCastException {
        if (!isAscii()) {
            throw new Secs2TypeCastException("cannot cast to Binary, actual is " + formatCode().name());
        }
        return (Ascii) this;
    }

    default Jis8 asJis8() throws Secs2TypeCastException {
        if (!isJis8()) {
            throw new Secs2TypeCastException("cannot cast to Jis8, actual is " + formatCode().name());
        }
        return (Jis8) this;
    }

    default Unicode asUnicode() throws Secs2TypeCastException {
        if (!isUnicode()) {
            throw new Secs2TypeCastException("cannot cast to Unicode, actual is " + formatCode().name());
        }
        return (Unicode) this;
    }

    default LIST asList() throws Secs2TypeCastException {
        if (!isLIST()) {
            throw new Secs2TypeCastException("cannot cast to LIST, actual is " + formatCode().name());
        }
        return (LIST) this;
    }
}
