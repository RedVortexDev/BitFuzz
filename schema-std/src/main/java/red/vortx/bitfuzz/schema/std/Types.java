package red.vortx.bitfuzz.schema.std;

import red.vortx.bitfuzz.schema.api.field.type.EndiannessTypeSpec;
import red.vortx.bitfuzz.schema.api.field.type.Type;
import red.vortx.bitfuzz.schema.api.field.type.TypeSpec;
import red.vortx.bitfuzz.schema.core.Primitives;

/// Standard types that can be used in a schema. Includes endianness aware types and extended types.
public enum Types {
    ;

    // Primitive + endianness aware

    public static final Type<Byte> BYTE = Primitives.BYTE;
    public static final Type<Short> SHORT_BE = Primitives.SHORT;
    public static final Type<Short> SHORT_LE = Primitives.SHORT_LE;
    public static final TypeSpec<Short> SHORT = new EndiannessTypeSpec<>(SHORT_BE, SHORT_LE);
    public static final Type<Integer> INT_BE = Primitives.INT;
    public static final Type<Integer> INT_LE = Primitives.INT_LE;
    public static final TypeSpec<Integer> INT = new EndiannessTypeSpec<>(INT_BE, INT_LE);
    public static final Type<Long> LONG_BE = Primitives.LONG;
    public static final Type<Long> LONG_LE = Primitives.LONG_LE;
    public static final TypeSpec<Long> LONG = new EndiannessTypeSpec<>(LONG_BE, LONG_LE);
    public static final Type<Float> FLOAT_BE = Primitives.FLOAT;
    public static final Type<Float> FLOAT_LE = Primitives.FLOAT_LE;
    public static final TypeSpec<Float> FLOAT = new EndiannessTypeSpec<>(FLOAT_BE, FLOAT_LE);
    public static final Type<Double> DOUBLE_BE = Primitives.DOUBLE;
    public static final Type<Double> DOUBLE_LE = Primitives.DOUBLE_LE;
    public static final TypeSpec<Double> DOUBLE = new EndiannessTypeSpec<>(DOUBLE_BE, DOUBLE_LE);

    // Variable-length

    public static final Type<Integer> VAR_INT = new VarIntType();
    public static final Type<Long> VAR_LONG = new VarLongType();

}
