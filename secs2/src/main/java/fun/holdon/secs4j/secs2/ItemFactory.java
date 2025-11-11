package fun.holdon.secs4j.secs2;

import fun.holdon.secs4j.secs2.base.FormatCode;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class ItemFactory {
    private static final Map<FormatCode, Function<byte[], Item<?>>> instantSupplierMap = new HashMap<>();

    static {
        instantSupplierMap.put(FormatCode.INT1, Int1::new);
        instantSupplierMap.put(FormatCode.INT2, Int2::new);
        instantSupplierMap.put(FormatCode.INT4, Int4::new);
        instantSupplierMap.put(FormatCode.INT8, Int8::new);
        instantSupplierMap.put(FormatCode.UINT1, UInt1::new);
        instantSupplierMap.put(FormatCode.UINT2, UInt2::new);
        instantSupplierMap.put(FormatCode.UINT4, UInt4::new);
        instantSupplierMap.put(FormatCode.UINT8, UInt8::new);
        instantSupplierMap.put(FormatCode.FLOAT4, Float4::new);
        instantSupplierMap.put(FormatCode.FLOAT8, Float8::new);
        instantSupplierMap.put(FormatCode.ASCII, Ascii::new);
        instantSupplierMap.put(FormatCode.BOOLEAN, BOOLEAN::new);
        instantSupplierMap.put(FormatCode.BINARY, Binary::new);
        instantSupplierMap.put(FormatCode.JIS8, Jis8::new);
        instantSupplierMap.put(FormatCode.UNDEFINED, Unicode::new);
    }

    public static Item<?> newItem(FormatCode code, byte[] itemBodyBytes) {
        return instantSupplierMap.get(code).apply(itemBodyBytes);
    }
}
