package io.adjoe.joshi;

import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.kd4;
import defpackage.oz;
import io.adjoe.joshi.internal.Util;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\"#B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J(\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\r2\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lio/adjoe/joshi/StandardJsonAdapters;", "Lio/adjoe/joshi/JsonAdapter$Factory;", "()V", "BOOLEAN_JSON_ADAPTER", "Lio/adjoe/joshi/JsonAdapter;", "", "BYTE_JSON_ADAPTER", "", "CHARACTER_JSON_ADAPTER", "", "DOUBLE_JSON_ADAPTER", "", "ERROR_FORMAT", "", "FLOAT_JSON_ADAPTER", "", "INTEGER_JSON_ADAPTER", "", "LONG_JSON_ADAPTER", "", "SHORT_JSON_ADAPTER", "", "STRING_JSON_ADAPTER", "create", "type", "Ljava/lang/reflect/Type;", "joshi", "Lio/adjoe/joshi/Joshi;", "rangeCheckNextInt", "reader", "Lio/adjoe/joshi/JsonReader;", "typeMessage", "min", AppLovinMediationProvider.MAX, "EnumJsonAdapter", "ObjectJsonAdapter", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StandardJsonAdapters implements JsonAdapter.Factory {

    @NotNull
    private static final String ERROR_FORMAT = "Expected %s but was %s at path %s";

    @NotNull
    public static final StandardJsonAdapters INSTANCE = new StandardJsonAdapters();

    @NotNull
    private static final JsonAdapter<Boolean> BOOLEAN_JSON_ADAPTER = new StandardJsonAdapters$BOOLEAN_JSON_ADAPTER$1();

    @NotNull
    private static final JsonAdapter<Byte> BYTE_JSON_ADAPTER = new StandardJsonAdapters$BYTE_JSON_ADAPTER$1();

    @NotNull
    private static final JsonAdapter<Character> CHARACTER_JSON_ADAPTER = new StandardJsonAdapters$CHARACTER_JSON_ADAPTER$1();

    @NotNull
    private static final JsonAdapter<Double> DOUBLE_JSON_ADAPTER = new StandardJsonAdapters$DOUBLE_JSON_ADAPTER$1();

    @NotNull
    private static final JsonAdapter<Float> FLOAT_JSON_ADAPTER = new StandardJsonAdapters$FLOAT_JSON_ADAPTER$1();

    @NotNull
    private static final JsonAdapter<Integer> INTEGER_JSON_ADAPTER = new StandardJsonAdapters$INTEGER_JSON_ADAPTER$1();

    @NotNull
    private static final JsonAdapter<Long> LONG_JSON_ADAPTER = new StandardJsonAdapters$LONG_JSON_ADAPTER$1();

    @NotNull
    private static final JsonAdapter<Short> SHORT_JSON_ADAPTER = new StandardJsonAdapters$SHORT_JSON_ADAPTER$1();

    @NotNull
    private static final JsonAdapter<String> STRING_JSON_ADAPTER = new StandardJsonAdapters$STRING_JSON_ADAPTER$1();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\u0006J\u0015\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\u000bH\u0016R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lio/adjoe/joshi/StandardJsonAdapters$EnumJsonAdapter;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lio/adjoe/joshi/JsonAdapter;", "enumType", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "constants", "", "[Ljava/lang/Enum;", "nameStrings", "", "[Ljava/lang/String;", "options", "Lio/adjoe/joshi/JsonReader$Options;", "fromJson", "reader", "Lio/adjoe/joshi/JsonReader;", "(Lio/adjoe/joshi/JsonReader;)Ljava/lang/Enum;", "toJson", "", "writer", "Lio/adjoe/joshi/JsonWriter;", "value", "(Lio/adjoe/joshi/JsonWriter;Ljava/lang/Enum;)V", "toString", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class EnumJsonAdapter<T extends Enum<T>> extends JsonAdapter<T> {

        @NotNull
        private final T[] constants;

        @NotNull
        private final Class<T> enumType;

        @NotNull
        private final String[] nameStrings;

        @NotNull
        private JsonReader.Options options;

        public EnumJsonAdapter(@NotNull Class<T> cls) {
            cls.getClass();
            this.enumType = cls;
            T[] enumConstants = cls.getEnumConstants();
            enumConstants.getClass();
            T[] tArr = enumConstants;
            this.constants = tArr;
            int length = tArr.length;
            String[] strArr = new String[length];
            for (int i2 = 0; i2 < length; i2++) {
                String strName = this.constants[i2].name();
                try {
                    Field field = this.enumType.getField(strName);
                    field.getClass();
                    strArr[i2] = Util.jsonName(field, strName);
                } catch (NoSuchFieldException e) {
                    throw new AssertionError("Missing field in ".concat(this.enumType.getName()), e);
                }
            }
            this.nameStrings = strArr;
            this.options = JsonReader.Options.INSTANCE.of((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        @Override // io.adjoe.joshi.JsonAdapter
        @NotNull
        public final T fromJson(@NotNull JsonReader reader) throws IOException {
            reader.getClass();
            int iSelectString = reader.selectString(this.options);
            if (iSelectString != -1) {
                return this.constants[iSelectString];
            }
            String path = reader.getPath();
            String strNextString = reader.nextString();
            throw new JsonDataException("Expected one of " + oz.N(this.nameStrings) + " but was " + strNextString + " at path " + path);
        }

        @Override // io.adjoe.joshi.JsonAdapter
        public final void toJson(@NotNull JsonWriter writer, @Nullable T value) throws IOException {
            writer.getClass();
            writer.value(this.nameStrings[value.ordinal()]);
        }

        @NotNull
        public final String toString() {
            return "JsonAdapter(" + this.enumType.getName() + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00192\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u000fH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lio/adjoe/joshi/StandardJsonAdapters$ObjectJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "", "joshi", "Lio/adjoe/joshi/Joshi;", "(Lio/adjoe/joshi/Joshi;)V", "booleanAdapter", "", "doubleAdapter", "", "listJsonAdapter", "", "mapAdapter", "", "stringAdapter", "", "fromJson", "reader", "Lio/adjoe/joshi/JsonReader;", "toJson", "", "writer", "Lio/adjoe/joshi/JsonWriter;", "value", "toJsonType", "Ljava/lang/Class;", "valueClass", "toString", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ObjectJsonAdapter extends JsonAdapter<Object> {

        @NotNull
        private final JsonAdapter<Boolean> booleanAdapter;

        @NotNull
        private final JsonAdapter<Double> doubleAdapter;

        @NotNull
        private final Joshi joshi;

        @NotNull
        private final JsonAdapter<List<?>> listJsonAdapter;

        @NotNull
        private final JsonAdapter<Map<?, ?>> mapAdapter;

        @NotNull
        private final JsonAdapter<String> stringAdapter;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[JsonReader.Token.values().length];
                try {
                    iArr[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[JsonReader.Token.STRING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[JsonReader.Token.NUMBER.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[JsonReader.Token.BOOLEAN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[JsonReader.Token.NULL.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public ObjectJsonAdapter(@NotNull Joshi joshi) {
            joshi.getClass();
            this.joshi = joshi;
            this.listJsonAdapter = joshi.adapter(List.class);
            this.mapAdapter = joshi.adapter(Map.class);
            this.stringAdapter = joshi.adapter(String.class);
            this.doubleAdapter = joshi.adapter(Double.TYPE);
            this.booleanAdapter = joshi.adapter(Boolean.TYPE);
        }

        private final Class<?> toJsonType(Class<?> valueClass) {
            if (Map.class.isAssignableFrom(valueClass)) {
                return Map.class;
            }
            return Collection.class.isAssignableFrom(valueClass) ? Collection.class : valueClass;
        }

        @Override // io.adjoe.joshi.JsonAdapter
        @Nullable
        public final Object fromJson(@NotNull JsonReader reader) throws IOException {
            reader.getClass();
            switch (WhenMappings.$EnumSwitchMapping$0[reader.peek().ordinal()]) {
                case 1:
                    return this.listJsonAdapter.fromJson(reader);
                case 2:
                    return this.mapAdapter.fromJson(reader);
                case 3:
                    return this.stringAdapter.fromJson(reader);
                case 4:
                    return this.doubleAdapter.fromJson(reader);
                case 5:
                    return this.booleanAdapter.fromJson(reader);
                case 6:
                    reader.nextNull();
                    return null;
                default:
                    StringBuilder sb = new StringBuilder("Expected a value but was ");
                    sb.append(reader.peek());
                    kd4.j(sb, " at path ", reader.getPath());
                    return null;
            }
        }

        @Override // io.adjoe.joshi.JsonAdapter
        public final void toJson(@NotNull JsonWriter writer, @Nullable Object value) throws IOException {
            writer.getClass();
            Class<?> cls = value.getClass();
            if (!cls.equals(Object.class)) {
                this.joshi.adapter((Type) toJsonType(cls)).toJson(writer, value);
            } else {
                writer.beginObject();
                writer.endObject();
            }
        }

        @NotNull
        public final String toString() {
            return "JsonAdapter(Object)";
        }
    }

    private StandardJsonAdapters() {
    }

    @Override // io.adjoe.joshi.JsonAdapter.Factory
    @Nullable
    public final JsonAdapter<?> create(@NotNull Type type, @NotNull Joshi joshi) {
        type.getClass();
        joshi.getClass();
        if (type == Boolean.TYPE) {
            return BOOLEAN_JSON_ADAPTER;
        }
        if (type == Byte.TYPE) {
            return BYTE_JSON_ADAPTER;
        }
        if (type == Character.TYPE) {
            return CHARACTER_JSON_ADAPTER;
        }
        if (type == Double.TYPE) {
            return DOUBLE_JSON_ADAPTER;
        }
        if (type == Float.TYPE) {
            return FLOAT_JSON_ADAPTER;
        }
        if (type == Integer.TYPE) {
            return INTEGER_JSON_ADAPTER;
        }
        if (type == Long.TYPE) {
            return LONG_JSON_ADAPTER;
        }
        if (type == Short.TYPE) {
            return SHORT_JSON_ADAPTER;
        }
        if (type == Boolean.class) {
            return BOOLEAN_JSON_ADAPTER.nullSafe();
        }
        if (type == Byte.class) {
            return BYTE_JSON_ADAPTER.nullSafe();
        }
        if (type == Character.class) {
            return CHARACTER_JSON_ADAPTER.nullSafe();
        }
        if (type == Double.class) {
            return DOUBLE_JSON_ADAPTER.nullSafe();
        }
        if (type == Float.class) {
            return FLOAT_JSON_ADAPTER.nullSafe();
        }
        if (type == Integer.class) {
            return INTEGER_JSON_ADAPTER.nullSafe();
        }
        if (type == Long.class) {
            return LONG_JSON_ADAPTER.nullSafe();
        }
        if (type == Short.class) {
            return SHORT_JSON_ADAPTER.nullSafe();
        }
        if (type == String.class) {
            return STRING_JSON_ADAPTER.nullSafe();
        }
        if (type == Object.class) {
            return new ObjectJsonAdapter(joshi).nullSafe();
        }
        Class<?> rawType = _JoshiKotlinTypesExtensionsKt.getRawType(type);
        JsonAdapter<?> jsonAdapterGeneratedAdapter = Util.generatedAdapter(joshi, type, rawType);
        if (jsonAdapterGeneratedAdapter != null) {
            return jsonAdapterGeneratedAdapter;
        }
        if (rawType.isEnum()) {
            return new EnumJsonAdapter(rawType).nullSafe();
        }
        return null;
    }

    public final int rangeCheckNextInt(@NotNull JsonReader reader, @Nullable String typeMessage, int min, int max) throws IOException {
        reader.getClass();
        int iNextInt = reader.nextInt();
        if (min > iNextInt || iNextInt > max) {
            throw new JsonDataException(String.format(ERROR_FORMAT, Arrays.copyOf(new Object[]{typeMessage, Integer.valueOf(iNextInt), reader.getPath()}, 3)));
        }
        return iNextInt;
    }
}
