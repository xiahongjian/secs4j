package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.FormatCode;

import java.nio.charset.StandardCharsets;

public class Ascii extends StringItem {
    public Ascii() {
        super(FormatCode.ASCII, StandardCharsets.US_ASCII);
    }

    public Ascii(byte[] bytes) {
        super(FormatCode.ASCII, StandardCharsets.US_ASCII, bytes);
    }

    public Ascii(String string) {
        super(FormatCode.ASCII, StandardCharsets.US_ASCII, string);
    }
}
