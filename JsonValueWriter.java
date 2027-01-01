package io.adjoe.joshi;

import defpackage.ho3;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.l57;
import defpackage.xla;
import defpackage.zg0;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\u0010\t\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\r\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u000f\u001a\u00020\u0001H\u0016J\b\u0010\u0010\u001a\u00020\u0001H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0001H\u0016J\b\u0010\u0014\u001a\u00020\u0001H\u0016J\b\u0010\u0015\u001a\u00020\u0012H\u0016J\u0010\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0004H\u0016J\b\u0010\u0017\u001a\u00020\u0001H\u0016J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0017\u0010\u0019\u001a\u00020\u00012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001cH\u0016J\u0010\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001dH\u0016J\u0012\u0010\u0019\u001a\u00020\u00012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010\u0019\u001a\u00020\u00012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u001f\u001a\u00020 H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006!"}, d2 = {"Lio/adjoe/joshi/JsonValueWriter;", "Lio/adjoe/joshi/JsonWriter;", "()V", "deferredName", "", "stack", "", "", "getStack", "()[Ljava/lang/Object;", "setStack", "([Ljava/lang/Object;)V", "[Ljava/lang/Object;", "add", "newTop", "beginArray", "beginObject", "close", "", "endArray", "endObject", "flush", "name", "nullValue", "root", "value", "", "(Ljava/lang/Boolean;)Lio/adjoe/joshi/JsonWriter;", "", "", "", "valueSink", "Ljava/io/Writer;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JsonValueWriter extends JsonWriter {

    @Nullable
    private String deferredName;

    @NotNull
    private Object[] stack;

    public JsonValueWriter() {
        super(null);
        this.stack = new Object[32];
        pushScope(6);
    }

    public static final /* synthetic */ JsonValueWriter access$add(JsonValueWriter jsonValueWriter, Object obj) {
        jsonValueWriter.add(obj);
        return jsonValueWriter;
    }

    private final JsonValueWriter add(Object newTop) {
        int iPeekScope = peekScope();
        int i2 = this.stackSize;
        if (i2 == 1) {
            if (iPeekScope != 6) {
                j2b.h("JSON must have only one top-level value.");
                return null;
            }
            this.scopes[i2 - 1] = 7;
            this.stack[i2 - 1] = newTop;
            return this;
        }
        if (iPeekScope != 3 || this.deferredName == null) {
            if (iPeekScope == 1) {
                Object obj = this.stack[i2 - 1];
                obj.getClass();
                xla.b(obj).add(newTop);
                return this;
            }
            if (iPeekScope == 9) {
                j2b.h("Sink from valueSink() was not closed");
                return null;
            }
            j2b.h("Nesting problem.");
            return null;
        }
        if (newTop != null || getSerializeNulls()) {
            Object obj2 = this.stack[this.stackSize - 1];
            obj2.getClass();
            Object objPut = xla.c(obj2).put(this.deferredName, newTop);
            if (objPut != null) {
                throw new IllegalArgumentException(("Map key '" + this.deferredName + "' has multiple values at path " + getPath() + ": " + objPut + " and " + newTop).toString());
            }
        }
        this.deferredName = null;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter beginArray() {
        if (this.promoteValueToName) {
            zg0.u("Array cannot be used as a map key in JSON at path ".concat(getPath()));
            return null;
        }
        int i2 = this.stackSize;
        int i3 = this.flattenStackSize;
        if (i2 == i3 && this.scopes[i2 - 1] == 1) {
            this.flattenStackSize = ~i3;
            return this;
        }
        checkStack();
        ArrayList arrayList = new ArrayList();
        add(arrayList);
        Object[] objArr = this.stack;
        int i4 = this.stackSize;
        objArr[i4] = arrayList;
        this.pathIndices[i4] = 0;
        pushScope(1);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter beginObject() {
        Comparator comparator = null;
        Object[] objArr = 0;
        if (this.promoteValueToName) {
            zg0.u("Object cannot be used as a map key in JSON at path ".concat(getPath()));
            return null;
        }
        int i2 = this.stackSize;
        int i3 = this.flattenStackSize;
        int i4 = 1;
        if (i2 == i3 && this.scopes[i2 - 1] == 3) {
            this.flattenStackSize = ~i3;
            return this;
        }
        checkStack();
        LinkedHashTreeMap linkedHashTreeMap = new LinkedHashTreeMap(comparator, i4, objArr == true ? 1 : 0);
        add(linkedHashTreeMap);
        this.stack[this.stackSize] = linkedHashTreeMap;
        pushScope(3);
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i2 = this.stackSize;
        if (i2 > 1 || (i2 == 1 && this.scopes[0] != 7)) {
            ho3.h("Incomplete document");
        } else {
            this.stackSize = 0;
        }
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter endArray() {
        if (peekScope() != 1) {
            j2b.h("Nesting problem.");
            return null;
        }
        int i2 = this.stackSize;
        int i3 = this.flattenStackSize;
        if (i2 == (~i3)) {
            this.flattenStackSize = ~i3;
            return this;
        }
        int i4 = i2 - 1;
        this.stackSize = i4;
        this.stack[i4] = null;
        int[] iArr = this.pathIndices;
        int i5 = i2 - 2;
        iArr[i5] = iArr[i5] + 1;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter endObject() {
        if (peekScope() != 3) {
            j2b.h("Nesting problem.");
            return null;
        }
        if (this.deferredName != null) {
            l57.q(this.deferredName, "Dangling name: ");
            return null;
        }
        int i2 = this.stackSize;
        int i3 = this.flattenStackSize;
        if (i2 == (~i3)) {
            this.flattenStackSize = ~i3;
            return this;
        }
        this.promoteValueToName = false;
        int i4 = i2 - 1;
        this.stackSize = i4;
        this.stack[i4] = null;
        this.pathNames[i4] = null;
        int[] iArr = this.pathIndices;
        int i5 = i2 - 2;
        iArr[i5] = iArr[i5] + 1;
        return this;
    }

    @Override // java.io.Flushable
    public final void flush() {
        if (this.stackSize != 0) {
            return;
        }
        j2b.h("JsonWriter is closed.");
    }

    @NotNull
    public final Object[] getStack() {
        return this.stack;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter name(@NotNull String name) {
        name.getClass();
        if (this.stackSize == 0) {
            j2b.h("JsonWriter is closed.");
            return null;
        }
        if (peekScope() != 3 || this.deferredName != null || this.promoteValueToName) {
            j2b.h("Nesting problem.");
            return null;
        }
        this.deferredName = name;
        this.pathNames[this.stackSize - 1] = name;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter nullValue() {
        if (this.promoteValueToName) {
            zg0.u("null cannot be used as a map key in JSON at path ".concat(getPath()));
            return null;
        }
        add(null);
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize - 1;
        iArr[i2] = iArr[i2] + 1;
        return this;
    }

    @Nullable
    public final Object root() {
        int i2 = this.stackSize;
        if (i2 <= 1 && (i2 != 1 || this.scopes[0] == 7)) {
            return this.stack[0];
        }
        j2b.h("Incomplete document");
        return null;
    }

    public final void setStack(@NotNull Object[] objArr) {
        objArr.getClass();
        this.stack = objArr;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter value(@Nullable Number value) {
        if (value == null) {
            nullValue();
            return this;
        }
        if (value instanceof Byte ? true : value instanceof Short ? true : value instanceof Integer ? true : value instanceof Long) {
            value(value.longValue());
            return this;
        }
        if (value instanceof Float ? true : value instanceof Double) {
            value(value.doubleValue());
            return this;
        }
        BigDecimal bigDecimal = value instanceof BigDecimal ? (BigDecimal) value : new BigDecimal(value.toString());
        if (this.promoteValueToName) {
            this.promoteValueToName = false;
            String string = bigDecimal.toString();
            string.getClass();
            name(string);
            return this;
        }
        add(bigDecimal);
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize - 1;
        iArr[i2] = iArr[i2] + 1;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final Writer valueSink() {
        if (this.promoteValueToName) {
            zg0.u("Writer cannot be used as a map key in JSON at path ".concat(getPath()));
            return null;
        }
        if (peekScope() == 9) {
            j2b.h("Sink from valueSink() was not closed");
            return null;
        }
        pushScope(9);
        final StringWriter stringWriter = new StringWriter();
        return new Writer() { // from class: io.adjoe.joshi.JsonValueWriter.valueSink.3
            @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                if (this.peekScope() == 9) {
                    Object[] stack = this.getStack();
                    JsonValueWriter jsonValueWriter = this;
                    int i2 = jsonValueWriter.stackSize;
                    if (stack[i2] == null) {
                        jsonValueWriter.stackSize = i2 - 1;
                        JsonReader.Companion companion = JsonReader.INSTANCE;
                        StringReader stringReader = new StringReader(stringWriter.toString());
                        companion.getClass();
                        Object jsonValue = new JsonUtf8Reader(stringReader).readJsonValue();
                        boolean serializeNulls = this.getSerializeNulls();
                        this.setSerializeNulls(true);
                        try {
                            JsonValueWriter.access$add(this, jsonValue);
                            this.setSerializeNulls(serializeNulls);
                            JsonValueWriter jsonValueWriter2 = this;
                            int[] iArr = jsonValueWriter2.pathIndices;
                            int i3 = jsonValueWriter2.stackSize - 1;
                            iArr[i3] = iArr[i3] + 1;
                            return;
                        } catch (Throwable th) {
                            this.setSerializeNulls(serializeNulls);
                            throw th;
                        }
                    }
                }
                l2c.o();
            }

            @Override // java.io.Writer, java.io.Flushable
            public final void flush() {
                stringWriter.flush();
            }

            @Override // java.io.Writer
            public final void write(@NotNull char[] cbuf, int off, int len) {
                cbuf.getClass();
                stringWriter.write(cbuf, off, len);
            }
        };
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter value(boolean value) {
        if (!this.promoteValueToName) {
            add(Boolean.valueOf(value));
            int[] iArr = this.pathIndices;
            int i2 = this.stackSize - 1;
            iArr[i2] = iArr[i2] + 1;
            return this;
        }
        zg0.u("Boolean cannot be used as a map key in JSON at path ".concat(getPath()));
        return null;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter value(@Nullable Boolean value) {
        if (!this.promoteValueToName) {
            add(value);
            int[] iArr = this.pathIndices;
            int i2 = this.stackSize - 1;
            iArr[i2] = iArr[i2] + 1;
            return this;
        }
        zg0.u("Boolean cannot be used as a map key in JSON at path ".concat(getPath()));
        return null;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter value(double value) {
        if (!getIsLenient() && (Double.isNaN(value) || value == Double.NEGATIVE_INFINITY || value == Double.POSITIVE_INFINITY)) {
            throw new IllegalArgumentException(("Numeric values must be finite, but was " + value).toString());
        }
        if (this.promoteValueToName) {
            this.promoteValueToName = false;
            name(String.valueOf(value));
            return this;
        }
        add(Double.valueOf(value));
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize - 1;
        iArr[i2] = iArr[i2] + 1;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter value(long value) {
        if (this.promoteValueToName) {
            this.promoteValueToName = false;
            name(String.valueOf(value));
            return this;
        }
        add(Long.valueOf(value));
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize - 1;
        iArr[i2] = iArr[i2] + 1;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter value(@Nullable String value) {
        if (this.promoteValueToName) {
            this.promoteValueToName = false;
            value.getClass();
            name(value);
            return this;
        }
        add(value);
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize - 1;
        iArr[i2] = iArr[i2] + 1;
        return this;
    }
}
