package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.AbstractItem;
import fun.holdon.secs4j.secs2.base.FormatCode;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public abstract class StringItem extends AbstractItem<byte[]> {
    protected Charset charset;

    public StringItem(FormatCode formatCode, Charset charset) {
        super(formatCode);
        this.charset = charset;
    }

    public StringItem(FormatCode formatCode, Charset charset, byte[] bodyBytes) {
        super(formatCode, bodyBytes);
        this.charset = charset;
    }

    public StringItem(FormatCode formatCode, Charset charset,  String string) {
        super(formatCode, string == null ? new byte[0] : string.getBytes(charset));
        this.charset = charset;
    }

    public String getAsString() {
        if (values.isEmpty()) {
            return "";
        }
        return new String(values.get(0), charset);
    }

    @Override
    protected byte[] readValueFrom(ByteBuffer buffer) {
        int remaining = buffer.remaining();
        byte[] bytes = new byte[remaining];
        buffer.get(bytes);
        return bytes;
    }

    @Override
    public void writeTo(ByteBuffer buffer, byte[] value) {
        buffer.put(value);
    }
}
