package io.adjoe.joshi;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.gha;
import defpackage.ij6;
import defpackage.js1;
import defpackage.kd4;
import defpackage.zg0;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.builders.MapBuilder;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 I2\u00020\u0001:\u0003IJKB\u0007\b\u0014¢\u0006\u0002\u0010\u0002B\u000f\b\u0014\u0012\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0002\u0010\u0004J\b\u0010\u001d\u001a\u00020\u001eH&J\b\u0010\u001f\u001a\u00020\u001eH&J\b\u0010 \u001a\u00020\u001eH&J\b\u0010!\u001a\u00020\u001eH&J\t\u0010\"\u001a\u00020\u0006H¦\u0002J\b\u0010#\u001a\u00020\u0006H&J\b\u0010$\u001a\u00020%H&J\b\u0010&\u001a\u00020\u0018H&J\b\u0010'\u001a\u00020(H&J\b\u0010)\u001a\u00020\u000eH&J\u0015\u0010*\u001a\u0004\u0018\u0001H+\"\u0004\b\u0000\u0010+H&¢\u0006\u0002\u0010,J\b\u0010-\u001a\u00020.H&J\b\u0010/\u001a\u00020\u000eH&J\b\u00100\u001a\u000201H&J\b\u00102\u001a\u00020\u0000H&J\b\u00103\u001a\u00020\u001eH&J\u0010\u00104\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u0018H\u0004J\b\u00106\u001a\u0004\u0018\u00010\u001cJ\u0010\u00107\u001a\u00020\u00182\u0006\u00108\u001a\u000209H&J\u0010\u0010:\u001a\u00020\u00182\u0006\u00108\u001a\u000209H&J+\u0010;\u001a\u00020\u001e\"\b\b\u0000\u0010+*\u00020\u001c2\f\u0010<\u001a\b\u0012\u0004\u0012\u0002H+0\u001b2\u0006\u0010=\u001a\u0002H+¢\u0006\u0002\u0010>J\b\u0010?\u001a\u00020\u001eH&J\b\u0010@\u001a\u00020\u001eH&J\u0011\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u000eH\u0084\bJ%\u0010D\u001a\u0004\u0018\u0001H+\"\b\b\u0000\u0010+*\u00020\u001c2\f\u0010<\u001a\b\u0012\u0004\u0012\u0002H+0\u001b¢\u0006\u0002\u0010EJ\u001a\u0010F\u001a\u00020G2\b\u0010=\u001a\u0004\u0018\u00010\u001c2\u0006\u0010H\u001a\u00020\u001cH\u0004R\u001c\u0010\u0005\u001a\u00020\u00068GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u00020\u00068GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u00128\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00148\u0004@\u0004X\u0085\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u00128\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00020\u00188\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R \u0010\u0019\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0001\u0002LM¨\u0006N"}, d2 = {"Lio/adjoe/joshi/JsonReader;", "Ljava/io/Closeable;", "()V", "copyFrom", "(Lio/adjoe/joshi/JsonReader;)V", "failOnUnknown", "", "()Z", "setFailOnUnknown", "(Z)V", "lenient", "isLenient", "setLenient", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "", "getPath", "()Ljava/lang/String;", "pathIndices", "", "pathNames", "", "[Ljava/lang/String;", Keys.WebAuth.REDIRECT_QUERY_SCOPE, "stackSize", "", "tags", "", "Ljava/lang/Class;", "", "beginArray", "", "beginObject", "endArray", "endObject", "hasNext", "nextBoolean", "nextDouble", "", "nextInt", "nextLong", "", "nextName", "nextNull", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "()Ljava/lang/Object;", "nextSource", "Ljava/io/Reader;", "nextString", "peek", "Lio/adjoe/joshi/JsonReader$Token;", "peekJson", "promoteNameToValue", "pushScope", "newTop", "readJsonValue", "selectName", "options", "Lio/adjoe/joshi/JsonReader$Options;", "selectString", "setTag", "clazz", "value", "(Ljava/lang/Class;Ljava/lang/Object;)V", "skipName", "skipValue", "syntaxError", "Lio/adjoe/joshi/JsonEncodingException;", "message", "tag", "(Ljava/lang/Class;)Ljava/lang/Object;", "typeMismatch", "Lio/adjoe/joshi/JsonDataException;", "expected", "Companion", "Options", "Token", "Lio/adjoe/joshi/JsonUtf8Reader;", "Lio/adjoe/joshi/JsonValueReader;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class JsonReader implements Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private boolean failOnUnknown;
    private boolean lenient;

    @NotNull
    protected int[] pathIndices;

    @NotNull
    protected String[] pathNames;

    @NotNull
    protected int[] scopes;
    protected int stackSize;

    @Nullable
    private Map<Class<?>, Object> tags;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lio/adjoe/joshi/JsonReader$Token;", "", "(Ljava/lang/String;I)V", "BEGIN_ARRAY", "END_ARRAY", "BEGIN_OBJECT", "END_OBJECT", "NAME", "STRING", "NUMBER", "BOOLEAN", "NULL", "END_DOCUMENT", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Token.values().length];
            try {
                iArr[Token.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Token.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Token.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Token.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Token.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Token.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private JsonReader(JsonReader jsonReader) {
        this.stackSize = jsonReader.stackSize;
        this.scopes = (int[]) jsonReader.scopes.clone();
        this.pathNames = (String[]) jsonReader.pathNames.clone();
        this.pathIndices = (int[]) jsonReader.pathIndices.clone();
        this.lenient = jsonReader.lenient;
        this.failOnUnknown = jsonReader.failOnUnknown;
    }

    @NotNull
    public static final JsonReader of(@NotNull Reader reader) {
        return INSTANCE.of(reader);
    }

    public abstract void beginArray() throws IOException;

    public abstract void beginObject() throws IOException;

    public abstract void endArray() throws IOException;

    public abstract void endObject() throws IOException;

    /* JADX INFO: renamed from: failOnUnknown, reason: from getter */
    public final boolean getFailOnUnknown() {
        return this.failOnUnknown;
    }

    @NotNull
    public final String getPath() {
        return JsonScope.getPath(this.stackSize, this.scopes, this.pathNames, this.pathIndices);
    }

    public abstract boolean hasNext() throws IOException;

    /* JADX INFO: renamed from: isLenient, reason: from getter */
    public final boolean getLenient() {
        return this.lenient;
    }

    public abstract boolean nextBoolean() throws IOException;

    public abstract double nextDouble() throws IOException;

    public abstract int nextInt() throws IOException;

    public abstract long nextLong() throws IOException;

    @NotNull
    public abstract String nextName() throws IOException;

    @Nullable
    public abstract <T> T nextNull() throws IOException;

    @NotNull
    public abstract Reader nextSource() throws IOException;

    @NotNull
    public abstract String nextString() throws IOException;

    @NotNull
    public abstract Token peek() throws IOException;

    @NotNull
    public abstract JsonReader peekJson();

    public abstract void promoteNameToValue() throws IOException;

    public final void pushScope(int newTop) {
        int i2 = this.stackSize;
        int[] iArr = this.scopes;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new JsonDataException("Nesting too deep at ".concat(getPath()));
            }
            this.scopes = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.pathNames;
            this.pathNames = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.pathIndices;
            this.pathIndices = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.scopes;
        int i3 = this.stackSize;
        this.stackSize = i3 + 1;
        iArr3[i3] = newTop;
    }

    @Nullable
    public final Object readJsonValue() throws IOException {
        switch (WhenMappings.$EnumSwitchMapping$0[peek().ordinal()]) {
            case 1:
                ListBuilder listBuilderA = kotlin.collections.a.a();
                beginArray();
                while (hasNext()) {
                    listBuilderA.add(readJsonValue());
                }
                endArray();
                return listBuilderA.build();
            case 2:
                MapBuilder mapBuilder = new MapBuilder();
                beginObject();
                while (true) {
                    if (!hasNext()) {
                        endObject();
                        return mapBuilder.build();
                    }
                    String strNextName = nextName();
                    Object jsonValue = readJsonValue();
                    Object objPut = mapBuilder.put(strNextName, jsonValue);
                    if (objPut != null) {
                        StringBuilder sbO = js1.o("Map key '", strNextName, "' has multiple values at path ");
                        sbO.append(getPath());
                        sbO.append(": ");
                        sbO.append(objPut);
                        sbO.append(" and ");
                        sbO.append(jsonValue);
                        throw new JsonDataException(sbO.toString());
                    }
                }
                break;
            case 3:
                return nextString();
            case 4:
                return Double.valueOf(nextDouble());
            case 5:
                return Boolean.valueOf(nextBoolean());
            case 6:
                nextNull();
                return null;
            default:
                StringBuilder sb = new StringBuilder("Expected a value but was ");
                sb.append(peek());
                kd4.j(sb, " at path ", getPath());
                return null;
        }
    }

    public abstract int selectName(@NotNull Options options) throws IOException;

    public abstract int selectString(@NotNull Options options) throws IOException;

    public final void setFailOnUnknown(boolean z) {
        this.failOnUnknown = z;
    }

    public final void setLenient(boolean z) {
        this.lenient = z;
    }

    public final <T> void setTag(@NotNull Class<T> clazz, @NotNull T value) {
        clazz.getClass();
        value.getClass();
        if (!clazz.isAssignableFrom(value.getClass())) {
            gha.i("Tag value must be of type ".concat(clazz.getName()));
            return;
        }
        Map linkedHashMap = this.tags;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            this.tags = linkedHashMap;
        }
        linkedHashMap.put(clazz, value);
    }

    public abstract void skipName() throws IOException;

    public abstract void skipValue() throws IOException;

    @NotNull
    public final JsonEncodingException syntaxError(@NotNull String message) throws JsonEncodingException {
        message.getClass();
        StringBuilder sbS = ij6.s(message, " at path ");
        sbS.append(getPath());
        throw new JsonEncodingException(sbS.toString());
    }

    @Nullable
    public final <T> T tag(@NotNull Class<T> clazz) {
        clazz.getClass();
        Map<Class<?>, Object> map = this.tags;
        if (map != null) {
            return (T) map.get(clazz);
        }
        return null;
    }

    @NotNull
    public final JsonDataException typeMismatch(@Nullable Object value, @NotNull Object expected) {
        expected.getClass();
        if (value == null) {
            return new JsonDataException("Expected " + expected + " but was null at path " + getPath());
        }
        return new JsonDataException("Expected " + expected + " but was " + value + ", a " + value.getClass().getName() + ", at path " + getPath());
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0017\b\u0002\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\tR\u001e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lio/adjoe/joshi/JsonReader$Options;", "", "strings", "", "", "([Ljava/lang/String;)V", "getStrings$core", "()[Ljava/lang/String;", "[Ljava/lang/String;", "", "Companion", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Options {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion();

        @NotNull
        private final String[] strings;

        private Options(String[] strArr) {
            this.strings = strArr;
        }

        @NotNull
        public static final Options of(@NotNull String... strArr) {
            return INSTANCE.of(strArr);
        }

        @NotNull
        /* JADX INFO: renamed from: getStrings$core, reason: from getter */
        public final String[] getStrings() {
            return this.strings;
        }

        @NotNull
        public final List<String> strings() {
            ListBuilder listBuilder = new ListBuilder(this.strings.length);
            for (String str : this.strings) {
                listBuilder.add(str);
            }
            return listBuilder.build();
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lio/adjoe/joshi/JsonReader$Options$Companion;", "", "()V", "of", "Lio/adjoe/joshi/JsonReader$Options;", "strings", "", "", "([Ljava/lang/String;)Lio/adjoe/joshi/JsonReader$Options;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final Options of(@NotNull String... strings) {
                strings.getClass();
                try {
                    return new Options((String[]) strings.clone(), null);
                } catch (IOException e) {
                    zg0.o(e);
                    return null;
                }
            }

            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public /* synthetic */ Options(String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
            this(strArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lio/adjoe/joshi/JsonReader$Companion;", "", "()V", "of", "Lio/adjoe/joshi/JsonReader;", "reader", "Ljava/io/Reader;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final JsonReader of(@NotNull Reader reader) {
            reader.getClass();
            return new JsonUtf8Reader(reader);
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ JsonReader(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private JsonReader() {
        this.scopes = new int[32];
        this.pathNames = new String[32];
        this.pathIndices = new int[32];
    }

    public /* synthetic */ JsonReader(JsonReader jsonReader, DefaultConstructorMarker defaultConstructorMarker) {
        this(jsonReader);
    }
}
