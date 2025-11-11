package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.FormatCode;

import java.nio.charset.StandardCharsets;

/**
 * 暂不支持
 */
public class Jis8 extends StringItem {
    public Jis8() {
        super(FormatCode.JIS8, StandardCharsets.UTF_8);
    }

    public Jis8(byte[] bytes) {
        super(FormatCode.JIS8, StandardCharsets.UTF_8, bytes);
    }

    public Jis8(String string) {
        super(FormatCode.JIS8, StandardCharsets.UTF_8, string);
    }
}
