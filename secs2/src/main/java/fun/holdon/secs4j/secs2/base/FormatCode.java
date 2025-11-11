package fun.holdon.secs4j.secs2.base;

public enum FormatCode {
    LIST((byte)  0x00, 1, "L"),
    // 0010 0000
    BINARY((byte) 0x20, 1, "B"),
    BOOLEAN((byte) 0x24, 1, "BOOLEAN"),
    ASCII((byte) 0x40, 1, "A"),
    JIS8((byte) 0x44, 1, "J"),
    UNICODE((byte) 0x48, 2, "UNICODE"),
    INT8((byte) 0x60, 8, "I8"),
    INT1((byte) 0x64, 1, "I1"),
    INT2((byte) 0x68, 2, "I2"),
    INT4((byte) 0x70, 4, "I4"),
    FLOAT8((byte) 0x80, 8, "F8"),
    FLOAT4((byte) 0x90, 4, "F4"),
    UINT8((byte) 0xA0, 8, "U8"),
    UINT1((byte) 0xA4, 1, "U1"),
    UINT2((byte) 0xA8, 2, "U2"),
    UINT4((byte) 0xB0, 4, "U4"),
    UNDEFINED((byte) 0xFF,  -1, "UNDEFINED"),
    ;

    /**
     * 格式值
     */
    private byte value;
    /**
     * 此种格式数据的字节数
     */
    private int size;
    /**
     * SML表示符号
     */
    private String notation;
    FormatCode(byte value, int size, String notation) {
        this.value = value;
        this.size = size;
        this.notation = notation;
    }

    public byte getValue() {
        return value;
    }

    public int getSize() {
        return size;
    }

    public String getNotation() {
        return notation;
    }

    public static FormatCode fromFormatByte(byte value) {
        byte v = (byte) (value & 0xf8);
        for (FormatCode formatCode : values()) {
            if (formatCode.getValue() == v) {
                return formatCode;
            }
        }
        throw new IllegalArgumentException("Invalid format code: " + v);
    }
}
