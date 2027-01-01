package io.adjoe.joshi;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.gha;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.zg0;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0010\t\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0001CB\u0007\b\u0004¢\u0006\u0002\u0010\u0003J\b\u0010$\u001a\u00020\u0000H&J\u0006\u0010%\u001a\u00020\u0007J\b\u0010&\u001a\u00020\u0000H&J\b\u0010'\u001a\u00020\u000fH\u0004J\b\u0010(\u001a\u00020\u0000H&J\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0007J\b\u0010,\u001a\u00020\u0000H&J\u0010\u0010-\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010#J\u0010\u0010.\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u0005H&J\b\u0010/\u001a\u00020\u0000H&J\b\u00100\u001a\u00020\u0007H\u0004J\u0006\u0010\u001a\u001a\u00020*J\u0010\u00101\u001a\u00020*2\u0006\u00102\u001a\u00020\u0007H\u0004J\u0010\u00103\u001a\u00020*2\u0006\u00104\u001a\u00020\u0007H\u0004J+\u00105\u001a\u00020*\"\b\b\u0000\u00106*\u00020#2\f\u00107\u001a\b\u0012\u0004\u0012\u0002H60\"2\u0006\u0010\b\u001a\u0002H6¢\u0006\u0002\u00108J!\u00109\u001a\u0004\u0018\u0001H6\"\u0004\b\u0000\u001062\f\u00107\u001a\b\u0012\u0004\u0012\u0002H60\"¢\u0006\u0002\u0010:J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010;\u001a\u00020<J\u0010\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u000fH&J\u0017\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0002\u0010=J\u0010\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020>H&J\u0010\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020?H&J\u0012\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010@H&J\u0012\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0005H&J\b\u0010A\u001a\u00020BH&R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R$\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR\u0012\u0010\u0015\u001a\u00020\u00168\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00188\u0004@\u0004X\u0085\u000e¢\u0006\u0004\n\u0002\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u000f8\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u00020\u00168\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u0012\u0010\u001f\u001a\u00020\u00078\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R \u0010 \u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\"\u0012\u0004\u0012\u00020#\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0001\u0002DE¨\u0006F"}, d2 = {"Lio/adjoe/joshi/JsonWriter;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", "()V", "_indent", "", "flattenStackSize", "", "value", "indent", "getIndent", "()Ljava/lang/String;", "setIndent", "(Ljava/lang/String;)V", "isLenient", "", "()Z", "setLenient", "(Z)V", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "getPath", "pathIndices", "", "pathNames", "", "[Ljava/lang/String;", "promoteValueToName", Keys.WebAuth.REDIRECT_QUERY_SCOPE, "serializeNulls", "getSerializeNulls", "setSerializeNulls", "stackSize", "tags", "", "Ljava/lang/Class;", "", "beginArray", "beginFlatten", "beginObject", "checkStack", "endArray", "endFlatten", "", BidResponsed.KEY_TOKEN, "endObject", "jsonValue", "name", "nullValue", "peekScope", "pushScope", "newTop", "replaceTop", "topOfStack", "setTag", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "clazz", "(Ljava/lang/Class;Ljava/lang/Object;)V", "tag", "(Ljava/lang/Class;)Ljava/lang/Object;", "source", "Ljava/io/Reader;", "(Ljava/lang/Boolean;)Lio/adjoe/joshi/JsonWriter;", "", "", "", "valueSink", "Ljava/io/Writer;", "Companion", "Lio/adjoe/joshi/JsonUtf8Writer;", "Lio/adjoe/joshi/JsonValueWriter;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class JsonWriter implements Closeable, Flushable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    protected String _indent;
    protected int flattenStackSize;
    private boolean isLenient;

    @NotNull
    protected int[] pathIndices;

    @NotNull
    protected String[] pathNames;
    protected boolean promoteValueToName;

    @NotNull
    protected int[] scopes;
    private boolean serializeNulls;
    protected int stackSize;

    @Nullable
    private Map<Class<?>, Object> tags;

    private JsonWriter() {
        this.scopes = new int[32];
        this.pathNames = new String[32];
        this.pathIndices = new int[32];
        this.flattenStackSize = -1;
    }

    @NotNull
    public static final JsonWriter of(@NotNull Writer writer) {
        return INSTANCE.of(writer);
    }

    @NotNull
    public abstract JsonWriter beginArray() throws IOException;

    public final int beginFlatten() {
        int iPeekScope = peekScope();
        if (iPeekScope != 5 && iPeekScope != 3 && iPeekScope != 2 && iPeekScope != 1) {
            j2b.h("Nesting problem.");
            return 0;
        }
        int i2 = this.flattenStackSize;
        this.flattenStackSize = this.stackSize;
        return i2;
    }

    @NotNull
    public abstract JsonWriter beginObject() throws IOException;

    public final boolean checkStack() {
        int i2 = this.stackSize;
        int[] iArr = this.scopes;
        if (i2 != iArr.length) {
            return false;
        }
        if (i2 == 256) {
            throw new JsonDataException("Nesting too deep at " + getPath() + ": circular reference?");
        }
        this.scopes = Arrays.copyOf(iArr, iArr.length * 2);
        String[] strArr = this.pathNames;
        this.pathNames = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        int[] iArr2 = this.pathIndices;
        this.pathIndices = Arrays.copyOf(iArr2, iArr2.length * 2);
        if (!(this instanceof JsonValueWriter)) {
            return true;
        }
        JsonValueWriter jsonValueWriter = (JsonValueWriter) this;
        jsonValueWriter.setStack(Arrays.copyOf(jsonValueWriter.getStack(), jsonValueWriter.getStack().length * 2));
        return true;
    }

    @NotNull
    public abstract JsonWriter endArray() throws IOException;

    public final void endFlatten(int token) {
        this.flattenStackSize = token;
    }

    @NotNull
    public abstract JsonWriter endObject() throws IOException;

    @NotNull
    public String getIndent() {
        String str = this._indent;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getPath() {
        return JsonScope.getPath(this.stackSize, this.scopes, this.pathNames, this.pathIndices);
    }

    public final boolean getSerializeNulls() {
        return this.serializeNulls;
    }

    /* JADX INFO: renamed from: isLenient, reason: from getter */
    public final boolean getIsLenient() {
        return this.isLenient;
    }

    @NotNull
    public final JsonWriter jsonValue(@Nullable Object value) throws IOException {
        if (value instanceof Map) {
            beginObject();
            for (Map.Entry entry : ((Map) value).entrySet()) {
                Object key = entry.getKey();
                Object value2 = entry.getValue();
                if (key == null) {
                    zg0.p("Map keys must be non-null");
                    return null;
                }
                if (!(key instanceof String)) {
                    gha.i("Map keys must be of type String: ".concat(key.getClass().getName()));
                    return null;
                }
                name((String) key);
                jsonValue(value2);
            }
            endObject();
            return this;
        }
        if (value instanceof List) {
            beginArray();
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                jsonValue(it.next());
            }
            endArray();
            return this;
        }
        if (value instanceof String) {
            value((String) value);
            return this;
        }
        if (value instanceof Boolean) {
            value(((Boolean) value).booleanValue());
            return this;
        }
        if (value instanceof Double) {
            value(((Number) value).doubleValue());
            return this;
        }
        if (value instanceof Long) {
            value(((Number) value).longValue());
            return this;
        }
        if (value instanceof Number) {
            value((Number) value);
            return this;
        }
        if (value == null) {
            nullValue();
            return this;
        }
        zg0.p("Unsupported type: ".concat(value.getClass().getName()));
        return null;
    }

    @NotNull
    public abstract JsonWriter name(@NotNull String name) throws IOException;

    @NotNull
    public abstract JsonWriter nullValue() throws IOException;

    public final int peekScope() {
        int i2 = this.stackSize;
        if (i2 != 0) {
            return this.scopes[i2 - 1];
        }
        j2b.h("JsonWriter is closed.");
        return 0;
    }

    public final void promoteValueToName() throws IOException {
        int iPeekScope = peekScope();
        if (iPeekScope == 5 || iPeekScope == 3) {
            this.promoteValueToName = true;
        } else {
            j2b.h("Nesting problem.");
        }
    }

    public final void pushScope(int newTop) {
        int[] iArr = this.scopes;
        int i2 = this.stackSize;
        this.stackSize = i2 + 1;
        iArr[i2] = newTop;
    }

    public final void replaceTop(int topOfStack) {
        this.scopes[this.stackSize - 1] = topOfStack;
    }

    public void setIndent(@NotNull String str) {
        str.getClass();
        if (str.length() == 0) {
            str = null;
        }
        this._indent = str;
    }

    public final void setLenient(boolean z) {
        this.isLenient = z;
    }

    public final void setSerializeNulls(boolean z) {
        this.serializeNulls = z;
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
    public abstract JsonWriter value(double value) throws IOException;

    @NotNull
    public abstract JsonWriter value(long value) throws IOException;

    @NotNull
    public final JsonWriter value(@NotNull Reader source) throws IOException {
        source.getClass();
        if (this.promoteValueToName) {
            zg0.u("Reader cannot be used as a map key in JSON at path ".concat(getPath()));
            return null;
        }
        Writer writerValueSink = valueSink();
        try {
            ki1.l(source, writerValueSink);
            writerValueSink.close();
            return this;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(writerValueSink, th);
                throw th2;
            }
        }
    }

    @NotNull
    public abstract JsonWriter value(@Nullable Boolean value) throws IOException;

    @NotNull
    public abstract JsonWriter value(@Nullable Number value) throws IOException;

    @NotNull
    public abstract JsonWriter value(@Nullable String value) throws IOException;

    @NotNull
    public abstract JsonWriter value(boolean value) throws IOException;

    @NotNull
    public abstract Writer valueSink() throws IOException;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lio/adjoe/joshi/JsonWriter$Companion;", "", "()V", "of", "Lio/adjoe/joshi/JsonWriter;", "writer", "Ljava/io/Writer;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final JsonWriter of(@NotNull Writer writer) {
            writer.getClass();
            return new JsonUtf8Writer(writer);
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ JsonWriter(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
