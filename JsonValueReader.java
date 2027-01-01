package io.adjoe.joshi;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.bl5;
import defpackage.j2b;
import defpackage.kd4;
import defpackage.l8c;
import defpackage.lz;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010&\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001>B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016J\t\u0010\u0010\u001a\u00020\u0011H\u0096\u0002J,\u0010\u0012\u001a\u0002H\u0013\"\u0004\b\u0000\u0010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0016H\u0082\b¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\u0015\u0010!\u001a\u0004\u0018\u0001H\u0013\"\u0004\b\u0000\u0010\u0013H\u0016¢\u0006\u0002\u0010\"J\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020 H\u0016J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u0001H\u0016J\b\u0010)\u001a\u00020\u000bH\u0016J\u0012\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010,\u001a\u00020\u000bH\u0002J\u001e\u0010-\u001a\u0002H\u0013\"\u0006\b\u0000\u0010\u0013\u0018\u00012\u0006\u0010.\u001a\u00020'H\u0082\b¢\u0006\u0002\u0010/J+\u0010-\u001a\u0004\u0018\u0001H\u0013\"\u0004\b\u0000\u0010\u00132\f\u00100\u001a\b\u0012\u0004\u0012\u0002H\u0013012\u0006\u0010.\u001a\u00020'H\u0002¢\u0006\u0002\u00102J\n\u00103\u001a\u0004\u0018\u000104H\u0002J\u0010\u00105\u001a\u00020\u001c2\u0006\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020\u001c2\u0006\u00106\u001a\u000207H\u0016J\b\u00109\u001a\u00020\u000bH\u0016J\b\u0010:\u001a\u00020\u000bH\u0016J\u0018\u0010;\u001a\u00020 2\u000e\u0010<\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030=H\u0002R\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\t¨\u0006?"}, d2 = {"Lio/adjoe/joshi/JsonValueReader;", "Lio/adjoe/joshi/JsonReader;", "root", "", "(Ljava/lang/Object;)V", "copyFrom", "(Lio/adjoe/joshi/JsonValueReader;)V", "stack", "", "[Ljava/lang/Object;", "beginArray", "", "beginObject", "close", "endArray", "endObject", "hasNext", "", "ifNotClosed", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "peeked", TtmlNode.TAG_BODY, "Lkotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "nextBoolean", "nextDouble", "", "nextInt", "", "nextLong", "", "nextName", "", "nextNull", "()Ljava/lang/Object;", "nextSource", "Ljava/io/Reader;", "nextString", "peek", "Lio/adjoe/joshi/JsonReader$Token;", "peekJson", "promoteNameToValue", "push", "newTop", "remove", "require", "expected", "(Lio/adjoe/joshi/JsonReader$Token;)Ljava/lang/Object;", "type", "Ljava/lang/Class;", "(Ljava/lang/Class;Lio/adjoe/joshi/JsonReader$Token;)Ljava/lang/Object;", "requireNull", "Ljava/lang/Void;", "selectName", "options", "Lio/adjoe/joshi/JsonReader$Options;", "selectString", "skipName", "skipValue", "stringKey", "entry", "", "JsonIterator", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JsonValueReader extends JsonReader {

    @NotNull
    private Object[] stack;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0010\u0000\n\u0002\u0010\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0014\u001a\u00020\u0000H\u0016J\t\u0010\u0015\u001a\u00020\u0016H\u0096\u0002J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0096\u0002R\u001b\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lio/adjoe/joshi/JsonValueReader$JsonIterator;", "", "", "", "endToken", "Lio/adjoe/joshi/JsonReader$Token;", "array", "", "next", "", "(Lio/adjoe/joshi/JsonReader$Token;[Ljava/lang/Object;I)V", "getArray", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", "getEndToken", "()Lio/adjoe/joshi/JsonReader$Token;", "getNext", "()I", "setNext", "(I)V", "clone", "hasNext", "", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class JsonIterator implements Iterator<Object>, Cloneable, bl5 {

        @NotNull
        private final Object[] array;

        @NotNull
        private final JsonReader.Token endToken;
        private int next;

        public JsonIterator(@NotNull JsonReader.Token token, @NotNull Object[] objArr, int i2) {
            token.getClass();
            objArr.getClass();
            this.endToken = token;
            this.array = objArr;
            this.next = i2;
        }

        @NotNull
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public final JsonIterator m666clone() {
            return new JsonIterator(this.endToken, this.array, this.next);
        }

        @NotNull
        public final Object[] getArray() {
            return this.array;
        }

        @NotNull
        public final JsonReader.Token getEndToken() {
            return this.endToken;
        }

        public final int getNext() {
            return this.next;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.next < this.array.length;
        }

        @Override // java.util.Iterator
        @Nullable
        public final Object next() {
            Object[] objArr = this.array;
            int i2 = this.next;
            this.next = i2 + 1;
            return objArr[i2];
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setNext(int i2) {
            this.next = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonValueReader(@NotNull JsonValueReader jsonValueReader) {
        super(jsonValueReader, null);
        jsonValueReader.getClass();
        this.stack = (Object[]) jsonValueReader.stack.clone();
        int i2 = this.stackSize;
        for (int i3 = 0; i3 < i2; i3++) {
            Object[] objArr = this.stack;
            Object obj = objArr[i3];
            if (obj instanceof JsonIterator) {
                objArr[i3] = ((JsonIterator) obj).m666clone();
            }
        }
    }

    private final <T> T ifNotClosed(Object peeked, Function0<? extends T> body) {
        if (peeked != JsonValueReaderKt.JSON_READER_CLOSED) {
            return (T) body.invoke();
        }
        j2b.h("JsonReader is closed");
        return null;
    }

    private final void push(Object newTop) {
        int i2 = this.stackSize;
        if (i2 == this.stack.length) {
            if (i2 == 256) {
                throw new JsonDataException("Nesting too deep at ".concat(getPath()));
            }
            int[] iArr = this.scopes;
            this.scopes = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.pathNames;
            this.pathNames = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.pathIndices;
            this.pathIndices = Arrays.copyOf(iArr2, iArr2.length * 2);
            Object[] objArr = this.stack;
            this.stack = Arrays.copyOf(objArr, objArr.length * 2);
        }
        Object[] objArr2 = this.stack;
        int i3 = this.stackSize;
        this.stackSize = i3 + 1;
        objArr2[i3] = newTop;
    }

    private final void remove() {
        int i2 = this.stackSize;
        int i3 = i2 - 1;
        this.stackSize = i3;
        Object[] objArr = this.stack;
        objArr[i3] = null;
        this.scopes[i3] = 0;
        if (i3 > 0) {
            int[] iArr = this.pathIndices;
            int i4 = i2 - 2;
            iArr[i4] = iArr[i4] + 1;
            Object obj = objArr[i2 - 2];
            if (obj instanceof Iterator) {
                Iterator it = (Iterator) obj;
                if (it.hasNext()) {
                    push(it.next());
                }
            }
        }
    }

    private final <T> T require(Class<T> type, JsonReader.Token expected) {
        int i2 = this.stackSize;
        Object obj = i2 != 0 ? this.stack[i2 - 1] : null;
        if (type.isInstance(obj)) {
            return type.cast(obj);
        }
        if (obj == null && expected == JsonReader.Token.NULL) {
            return null;
        }
        if (obj != JsonValueReaderKt.JSON_READER_CLOSED) {
            throw typeMismatch(obj, expected);
        }
        j2b.h("JsonReader is closed");
        return null;
    }

    private final Void requireNull() {
        return (Void) require(Void.class, JsonReader.Token.NULL);
    }

    private final String stringKey(Map.Entry<?, ?> entry) {
        Object key = entry.getKey();
        if (key instanceof String) {
            return (String) key;
        }
        throw typeMismatch(key, JsonReader.Token.NAME);
    }

    @Override // io.adjoe.joshi.JsonReader
    public final void beginArray() {
        JsonIterator jsonIterator = new JsonIterator(JsonReader.Token.END_ARRAY, ((List) require(List.class, JsonReader.Token.BEGIN_ARRAY)).toArray(new Object[0]), 0);
        Object[] objArr = this.stack;
        int i2 = this.stackSize;
        objArr[i2 - 1] = jsonIterator;
        this.scopes[i2 - 1] = 1;
        this.pathIndices[i2 - 1] = 0;
        if (jsonIterator.hasNext()) {
            push(jsonIterator.next());
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    public final void beginObject() {
        JsonIterator jsonIterator = new JsonIterator(JsonReader.Token.END_OBJECT, ((Map) require(Map.class, JsonReader.Token.BEGIN_OBJECT)).entrySet().toArray(new Object[0]), 0);
        Object[] objArr = this.stack;
        int i2 = this.stackSize;
        objArr[i2 - 1] = jsonIterator;
        this.scopes[i2 - 1] = 3;
        if (jsonIterator.hasNext()) {
            push(jsonIterator.next());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        lz.m(0, this.stackSize, null, this.stack);
        this.stack[0] = JsonValueReaderKt.JSON_READER_CLOSED;
        this.scopes[0] = 8;
        this.stackSize = 1;
    }

    @Override // io.adjoe.joshi.JsonReader
    public final void endArray() {
        JsonReader.Token token = JsonReader.Token.END_ARRAY;
        JsonIterator jsonIterator = (JsonIterator) require(JsonIterator.class, token);
        if (jsonIterator.getEndToken() != token || jsonIterator.hasNext()) {
            throw typeMismatch(jsonIterator, token);
        }
        remove();
    }

    @Override // io.adjoe.joshi.JsonReader
    public final void endObject() {
        JsonReader.Token token = JsonReader.Token.END_OBJECT;
        JsonIterator jsonIterator = (JsonIterator) require(JsonIterator.class, token);
        if (jsonIterator.getEndToken() != token || jsonIterator.hasNext()) {
            throw typeMismatch(jsonIterator, token);
        }
        this.pathNames[this.stackSize - 1] = null;
        remove();
    }

    @Override // io.adjoe.joshi.JsonReader
    public final boolean hasNext() {
        int i2 = this.stackSize;
        if (i2 == 0) {
            return false;
        }
        Object obj = this.stack[i2 - 1];
        return !(obj instanceof Iterator) || ((Iterator) obj).hasNext();
    }

    @Override // io.adjoe.joshi.JsonReader
    public final boolean nextBoolean() {
        boolean zBooleanValue = ((Boolean) require(Boolean.class, JsonReader.Token.BOOLEAN)).booleanValue();
        remove();
        return zBooleanValue;
    }

    @Override // io.adjoe.joshi.JsonReader
    public final double nextDouble() throws JsonEncodingException {
        double dDoubleValue;
        JsonReader.Token token = JsonReader.Token.NUMBER;
        Object objRequire = require(Object.class, token);
        if (objRequire instanceof Number) {
            dDoubleValue = ((Number) objRequire).doubleValue();
        } else {
            if (!(objRequire instanceof String)) {
                throw typeMismatch(objRequire, token);
            }
            try {
                dDoubleValue = Double.parseDouble((String) objRequire);
            } catch (NumberFormatException unused) {
                throw typeMismatch(objRequire, JsonReader.Token.NUMBER);
            }
        }
        if (getLenient() || !(Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
            remove();
            return dDoubleValue;
        }
        throw new JsonEncodingException("JSON forbids NaN and infinities: " + dDoubleValue + " at path " + getPath());
    }

    @Override // io.adjoe.joshi.JsonReader
    public final int nextInt() {
        int iIntValueExact;
        JsonReader.Token token = JsonReader.Token.NUMBER;
        Object objRequire = require(Object.class, token);
        if (objRequire instanceof Number) {
            iIntValueExact = ((Number) objRequire).intValue();
        } else {
            if (!(objRequire instanceof String)) {
                throw typeMismatch(objRequire, token);
            }
            try {
                try {
                    iIntValueExact = Integer.parseInt((String) objRequire);
                } catch (NumberFormatException unused) {
                    throw typeMismatch(objRequire, JsonReader.Token.NUMBER);
                }
            } catch (NumberFormatException unused2) {
                iIntValueExact = new BigDecimal((String) objRequire).intValueExact();
            }
        }
        remove();
        return iIntValueExact;
    }

    @Override // io.adjoe.joshi.JsonReader
    public final long nextLong() {
        long jLongValueExact;
        JsonReader.Token token = JsonReader.Token.NUMBER;
        Object objRequire = require(Object.class, token);
        if (objRequire instanceof Number) {
            jLongValueExact = ((Number) objRequire).longValue();
        } else {
            if (!(objRequire instanceof String)) {
                throw typeMismatch(objRequire, token);
            }
            try {
                try {
                    jLongValueExact = Long.parseLong((String) objRequire);
                } catch (NumberFormatException unused) {
                    throw typeMismatch(objRequire, JsonReader.Token.NUMBER);
                }
            } catch (NumberFormatException unused2) {
                jLongValueExact = new BigDecimal((String) objRequire).longValueExact();
            }
        }
        remove();
        return jLongValueExact;
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public final String nextName() {
        Map.Entry<?, ?> entry = (Map.Entry) require(Map.Entry.class, JsonReader.Token.NAME);
        String strStringKey = stringKey(entry);
        this.stack[this.stackSize - 1] = entry.getValue();
        this.pathNames[this.stackSize - 2] = strStringKey;
        return strStringKey;
    }

    @Override // io.adjoe.joshi.JsonReader
    @Nullable
    public final <T> T nextNull() {
        requireNull();
        remove();
        return null;
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public final Reader nextSource() throws IOException {
        Object jsonValue = readJsonValue();
        StringWriter stringWriter = new StringWriter();
        JsonWriter.INSTANCE.getClass();
        JsonUtf8Writer jsonUtf8Writer = new JsonUtf8Writer(stringWriter);
        try {
            jsonUtf8Writer.jsonValue(jsonValue);
            jsonUtf8Writer.close();
            return new StringReader(stringWriter.toString());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(jsonUtf8Writer, th);
                throw th2;
            }
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public final String nextString() {
        int i2 = this.stackSize;
        Object obj = i2 != 0 ? this.stack[i2 - 1] : null;
        if (obj instanceof String) {
            remove();
            return (String) obj;
        }
        if (obj instanceof Number) {
            remove();
            return ((Number) obj).toString();
        }
        if (obj != JsonValueReaderKt.JSON_READER_CLOSED) {
            throw typeMismatch(obj, JsonReader.Token.STRING);
        }
        j2b.h("JsonReader is closed");
        return null;
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public final JsonReader.Token peek() {
        int i2 = this.stackSize;
        if (i2 == 0) {
            return JsonReader.Token.END_DOCUMENT;
        }
        Object obj = this.stack[i2 - 1];
        if (obj instanceof JsonIterator) {
            return ((JsonIterator) obj).getEndToken();
        }
        if (obj instanceof List) {
            return JsonReader.Token.BEGIN_ARRAY;
        }
        if (obj instanceof Map) {
            return JsonReader.Token.BEGIN_OBJECT;
        }
        if (obj instanceof Map.Entry) {
            return JsonReader.Token.NAME;
        }
        if (obj instanceof String) {
            return JsonReader.Token.STRING;
        }
        if (obj instanceof Boolean) {
            return JsonReader.Token.BOOLEAN;
        }
        if (obj instanceof Number) {
            return JsonReader.Token.NUMBER;
        }
        if (obj == null) {
            return JsonReader.Token.NULL;
        }
        if (obj != JsonValueReaderKt.JSON_READER_CLOSED) {
            throw typeMismatch(obj, "a JSON value");
        }
        j2b.h("JsonReader is closed");
        return null;
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public final JsonReader peekJson() {
        return new JsonValueReader(this);
    }

    @Override // io.adjoe.joshi.JsonReader
    public final void promoteNameToValue() {
        if (hasNext()) {
            push(nextName());
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    public final int selectName(@NotNull JsonReader.Options options) {
        options.getClass();
        Map.Entry<?, ?> entry = (Map.Entry) require(Map.Entry.class, JsonReader.Token.NAME);
        String strStringKey = stringKey(entry);
        int length = options.getStrings().length;
        for (int i2 = 0; i2 < length; i2++) {
            if (Intrinsics.b(options.getStrings()[i2], strStringKey)) {
                this.stack[this.stackSize - 1] = entry.getValue();
                this.pathNames[this.stackSize - 2] = strStringKey;
                return i2;
            }
        }
        return -1;
    }

    @Override // io.adjoe.joshi.JsonReader
    public final int selectString(@NotNull JsonReader.Options options) {
        options.getClass();
        int i2 = this.stackSize;
        Object obj = i2 != 0 ? this.stack[i2 - 1] : null;
        if (!(obj instanceof String) && obj == JsonValueReaderKt.JSON_READER_CLOSED) {
            j2b.h("JsonReader is closed");
            return 0;
        }
        int length = options.getStrings().length;
        for (int i3 = 0; i3 < length; i3++) {
            if (Intrinsics.b(options.getStrings()[i3], obj)) {
                remove();
                return i3;
            }
        }
        return -1;
    }

    @Override // io.adjoe.joshi.JsonReader
    public final void skipName() {
        if (getFailOnUnknown()) {
            JsonReader.Token tokenPeek = peek();
            nextName();
            StringBuilder sb = new StringBuilder("Cannot skip unexpected ");
            sb.append(tokenPeek);
            kd4.o(sb, " at ", getPath());
            return;
        }
        Object value = ((Map.Entry) require(Map.Entry.class, JsonReader.Token.NAME)).getValue();
        Object[] objArr = this.stack;
        int i2 = this.stackSize;
        objArr[i2 - 1] = value;
        this.pathNames[i2 - 2] = "null";
    }

    @Override // io.adjoe.joshi.JsonReader
    public final void skipValue() {
        if (getFailOnUnknown()) {
            StringBuilder sb = new StringBuilder("Cannot skip unexpected ");
            sb.append(peek());
            kd4.o(sb, " at ", getPath());
            return;
        }
        int i2 = this.stackSize;
        if (i2 > 1) {
            this.pathNames[i2 - 2] = "null";
        }
        Object obj = i2 != 0 ? this.stack[i2 - 1] : null;
        if (obj instanceof JsonIterator) {
            StringBuilder sb2 = new StringBuilder("Expected a value but was ");
            sb2.append(peek());
            kd4.o(sb2, " at path ", getPath());
        } else if (obj instanceof Map.Entry) {
            Object obj2 = this.stack[i2 - 1];
            obj2.getClass();
            this.stack[this.stackSize - 1] = ((Map.Entry) obj2).getValue();
        } else {
            if (i2 > 0) {
                remove();
                return;
            }
            StringBuilder sb3 = new StringBuilder("Expected a value but was ");
            sb3.append(peek());
            kd4.o(sb3, " at path ", getPath());
        }
    }

    public JsonValueReader(@Nullable Object obj) {
        super((DefaultConstructorMarker) null);
        int[] iArr = this.scopes;
        int i2 = this.stackSize;
        iArr[i2] = 7;
        Object[] objArr = new Object[32];
        this.stack = objArr;
        this.stackSize = i2 + 1;
        objArr[i2] = obj;
    }

    private final <T> T require(JsonReader.Token expected) {
        Intrinsics.g();
        throw null;
    }
}
