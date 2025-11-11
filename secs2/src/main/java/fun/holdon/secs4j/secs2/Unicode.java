package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.FormatCode;

import java.nio.charset.StandardCharsets;

public class Unicode extends StringItem {
    public Unicode() {
        super(FormatCode.JIS8, StandardCharsets.UTF_8);
    }

    public Unicode(byte[] bytes) {
        super(FormatCode.JIS8, StandardCharsets.UTF_8, bytes);
    }

    public Unicode(String string) {
        super(FormatCode.JIS8, StandardCharsets.UTF_8, string);
    }
}
