package io.adjoe.joshi;

import com.tapjoy.TJAdUnitConstants;
import defpackage.ho3;
import defpackage.j2b;
import defpackage.kd4;
import defpackage.l57;
import defpackage.zg0;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\u0010\t\n\u0002\u0010\u0004\n\u0002\b\u0004\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001(B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u0001H\u0016J\b\u0010\u0012\u001a\u00020\u0001H\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0016J \u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0001H\u0016J\b\u0010\u001a\u001a\u00020\u0001H\u0016J\b\u0010\u001b\u001a\u00020\u000fH\u0016J\u0010\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u000fH\u0002J\b\u0010\u001e\u001a\u00020\u0001H\u0016J \u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0018H\u0002J\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020!H\u0016J\u0017\u0010\u0007\u001a\u00020\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0002\u0010\"J\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020#H\u0016J\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020$H\u0016J\u0012\u0010\u0007\u001a\u00020\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010%H\u0016J\u0012\u0010\u0007\u001a\u00020\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010&\u001a\u00020\u0003H\u0016J\b\u0010'\u001a\u00020\u000fH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lio/adjoe/joshi/JsonUtf8Writer;", "Lio/adjoe/joshi/JsonWriter;", "sink", "Ljava/io/Writer;", "(Ljava/io/Writer;)V", "deferredName", "", "value", "indent", "getIndent", "()Ljava/lang/String;", "setIndent", "(Ljava/lang/String;)V", "separator", "beforeName", "", "beforeValue", "beginArray", "beginObject", "close", "empty", "", "nonempty", "closeBracket", "", "endArray", "endObject", "flush", "name", "newline", "nullValue", "open", "openBracket", "", "(Ljava/lang/Boolean;)Lio/adjoe/joshi/JsonWriter;", "", "", "", "valueSink", "writeDeferredName", "Companion", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JsonUtf8Writer extends JsonWriter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static final String[] REPLACEMENT_CHARS = new String[128];

    @Nullable
    private String deferredName;

    @NotNull
    private String separator;

    @NotNull
    private final Writer sink;

    static {
        for (int i2 = 0; i2 < 32; i2++) {
            REPLACEMENT_CHARS[i2] = String.format("\\u%04x", Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
        }
        String[] strArr = REPLACEMENT_CHARS;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonUtf8Writer(@NotNull Writer writer) {
        super(null);
        writer.getClass();
        this.sink = writer;
        this.separator = ":";
        pushScope(6);
    }

    private final void beforeName() throws IOException {
        int iPeekScope = peekScope();
        if (iPeekScope == 5) {
            this.sink.write(44);
        } else if (iPeekScope != 3) {
            j2b.h("Nesting problem.");
            return;
        }
        newline();
        replaceTop(4);
    }

    private final void beforeValue() throws IOException {
        int iPeekScope = peekScope();
        int i2 = 2;
        if (iPeekScope == 1) {
            newline();
        } else if (iPeekScope == 2) {
            this.sink.write(44);
            newline();
        } else if (iPeekScope == 4) {
            this.sink.write(this.separator);
            i2 = 5;
        } else {
            if (iPeekScope == 9) {
                j2b.h("Sink from valueSink() was not closed");
                return;
            }
            i2 = 7;
            if (iPeekScope != 6) {
                if (iPeekScope != 7) {
                    j2b.h("Nesting problem.");
                    return;
                } else if (!getIsLenient()) {
                    j2b.h("JSON must have only one top-level value.");
                    return;
                }
            }
        }
        replaceTop(i2);
    }

    private final JsonWriter close(int empty, int nonempty, char closeBracket) throws IOException {
        int iPeekScope = peekScope();
        if (iPeekScope != nonempty && iPeekScope != empty) {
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
        int i4 = i2 - 1;
        this.stackSize = i4;
        this.pathNames[i4] = null;
        int[] iArr = this.pathIndices;
        int i5 = i2 - 2;
        iArr[i5] = iArr[i5] + 1;
        if (iPeekScope == nonempty) {
            newline();
        }
        this.sink.write(closeBracket);
        return this;
    }

    private final void newline() throws IOException {
        if (this._indent == null) {
            return;
        }
        this.sink.write("\n");
        int i2 = this.stackSize;
        for (int i3 = 1; i3 < i2; i3++) {
            this.sink.write(super.getIndent());
        }
    }

    private final JsonWriter open(int empty, int nonempty, char openBracket) throws IOException {
        int i2 = this.stackSize;
        int i3 = this.flattenStackSize;
        if (i2 == i3) {
            int[] iArr = this.scopes;
            if (iArr[i2 - 1] == empty || iArr[i2 - 1] == nonempty) {
                this.flattenStackSize = ~i3;
                return this;
            }
        }
        beforeValue();
        checkStack();
        pushScope(empty);
        this.pathIndices[this.stackSize - 1] = 0;
        this.sink.write(openBracket);
        return this;
    }

    public static final void string(@NotNull Writer writer, @NotNull String str) throws IOException {
        INSTANCE.string(writer, str);
    }

    private final void writeDeferredName() throws IOException {
        String str = this.deferredName;
        if (str != null) {
            beforeName();
            INSTANCE.string(this.sink, str);
            this.deferredName = null;
        }
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter beginArray() throws IOException {
        if (this.promoteValueToName) {
            zg0.u("Array cannot be used as a map key in JSON at path ".concat(getPath()));
            return null;
        }
        writeDeferredName();
        open(1, 2, '[');
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter beginObject() throws IOException {
        if (this.promoteValueToName) {
            zg0.u("Object cannot be used as a map key in JSON at path ".concat(getPath()));
            return null;
        }
        writeDeferredName();
        open(3, 5, '{');
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter endArray() throws IOException {
        close(1, 2, ']');
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter endObject() throws IOException {
        this.promoteValueToName = false;
        close(3, 5, '}');
        return this;
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.stackSize != 0) {
            this.sink.flush();
        } else {
            j2b.h("JsonWriter is closed.");
        }
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final String getIndent() {
        return super.getIndent();
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter name(@NotNull String name) {
        name.getClass();
        if (this.stackSize == 0) {
            j2b.h("JsonWriter is closed.");
            return null;
        }
        int iPeekScope = peekScope();
        if ((iPeekScope != 3 && iPeekScope != 5) || this.deferredName != null || this.promoteValueToName) {
            j2b.h("Nesting problem.");
            return null;
        }
        this.deferredName = name;
        this.pathNames[this.stackSize - 1] = name;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter nullValue() throws IOException {
        if (this.promoteValueToName) {
            zg0.u("null cannot be used as a map key in JSON at path ".concat(getPath()));
            return null;
        }
        if (this.deferredName != null) {
            if (!getSerializeNulls()) {
                this.deferredName = null;
                return this;
            }
            writeDeferredName();
        }
        beforeValue();
        this.sink.write("null");
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize - 1;
        iArr[i2] = iArr[i2] + 1;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    public final void setIndent(@NotNull String str) {
        str.getClass();
        super.setIndent(str);
        this.separator = str.length() > 0 ? ": " : ":";
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter value(double value) throws IOException {
        if (!getIsLenient() && (Double.isNaN(value) || Double.isInfinite(value))) {
            throw new IllegalArgumentException(("Numeric values must be finite, but was " + value).toString());
        }
        if (this.promoteValueToName) {
            this.promoteValueToName = false;
            name(String.valueOf(value));
            return this;
        }
        writeDeferredName();
        beforeValue();
        this.sink.write(String.valueOf(value));
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize - 1;
        iArr[i2] = iArr[i2] + 1;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final Writer valueSink() throws IOException {
        if (this.promoteValueToName) {
            zg0.u("valueSink cannot be used as a map key in JSON at path ".concat(getPath()));
            return null;
        }
        writeDeferredName();
        int iPeekScope = peekScope();
        final int i2 = 2;
        if (iPeekScope == 1) {
            newline();
        } else if (iPeekScope == 2) {
            this.sink.write(44);
            newline();
        } else if (iPeekScope == 4) {
            this.sink.write(this.separator);
            i2 = 5;
        } else {
            if (iPeekScope == 9) {
                j2b.h("Sink from valueSink() was not closed");
                return null;
            }
            i2 = 7;
            if (iPeekScope != 6) {
                if (iPeekScope != 7) {
                    j2b.h("Nesting problem.");
                    return null;
                }
                if (!getIsLenient()) {
                    j2b.h("JSON must have only one top-level value.");
                    return null;
                }
            }
        }
        replaceTop(9);
        return new Writer() { // from class: io.adjoe.joshi.JsonUtf8Writer.valueSink.2
            private boolean closed;

            @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                if (this.closed) {
                    return;
                }
                this.closed = true;
                if (JsonUtf8Writer.this.peekScope() != 9) {
                    j2b.h("Sink from valueSink() was not in streaming state");
                    return;
                }
                JsonUtf8Writer.this.replaceTop(i2);
                JsonUtf8Writer jsonUtf8Writer = JsonUtf8Writer.this;
                int[] iArr = jsonUtf8Writer.pathIndices;
                int i3 = jsonUtf8Writer.stackSize - 1;
                iArr[i3] = iArr[i3] + 1;
            }

            @Override // java.io.Writer, java.io.Flushable
            public final void flush() throws IOException {
                if (this.closed) {
                    return;
                }
                JsonUtf8Writer.this.sink.flush();
            }

            @Override // java.io.Writer
            public final void write(@NotNull char[] cbuf, int off, int len) throws IOException {
                cbuf.getClass();
                if (this.closed) {
                    j2b.h("valueSink() closed");
                } else {
                    JsonUtf8Writer.this.sink.write(cbuf, off, len);
                }
            }

            @Override // java.io.Writer
            public final void write(@NotNull String str, int off, int len) throws IOException {
                str.getClass();
                if (!this.closed) {
                    JsonUtf8Writer.this.sink.write(str, off, len);
                } else {
                    j2b.h("valueSink() closed");
                }
            }
        };
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007R\u0018\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\f"}, d2 = {"Lio/adjoe/joshi/JsonUtf8Writer$Companion;", "", "()V", "REPLACEMENT_CHARS", "", "", "[Ljava/lang/String;", "string", "", "sink", "Ljava/io/Writer;", "value", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final void string(@NotNull Writer sink, @NotNull String value) throws IOException {
            String str;
            sink.getClass();
            value.getClass();
            String[] strArr = JsonUtf8Writer.REPLACEMENT_CHARS;
            sink.write(34);
            int length = value.length();
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = value.charAt(i3);
                if (cCharAt < 128) {
                    str = strArr[cCharAt];
                } else if (cCharAt == 8232) {
                    str = "\\u2028";
                } else {
                    str = cCharAt == 8233 ? "\\u2029" : null;
                }
                if (str != null) {
                    if (i2 < i3) {
                        sink.write(value, i2, i3 - i2);
                    }
                    sink.write(str);
                    i2 = i3 + 1;
                }
            }
            if (i2 < length) {
                sink.write(value, i2, length - i2);
            }
            sink.write(34);
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.sink.close();
        int i2 = this.stackSize;
        if (i2 <= 1 && (i2 != 1 || this.scopes[0] == 7)) {
            this.stackSize = 0;
        } else {
            ho3.h("Incomplete document");
        }
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter value(boolean value) throws IOException {
        if (!this.promoteValueToName) {
            writeDeferredName();
            beforeValue();
            this.sink.write(value ? "true" : TJAdUnitConstants.String.FALSE);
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
    public final JsonWriter value(@Nullable Boolean value) throws IOException {
        if (value != null) {
            value(value.booleanValue());
            return this;
        }
        nullValue();
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter value(@Nullable String value) throws IOException {
        if (value == null) {
            nullValue();
            return this;
        }
        if (this.promoteValueToName) {
            this.promoteValueToName = false;
            name(value);
            return this;
        }
        writeDeferredName();
        beforeValue();
        INSTANCE.string(this.sink, value);
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize - 1;
        iArr[i2] = iArr[i2] + 1;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter value(long value) throws IOException {
        if (this.promoteValueToName) {
            this.promoteValueToName = false;
            name(String.valueOf(value));
            return this;
        }
        writeDeferredName();
        beforeValue();
        this.sink.write(String.valueOf(value));
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize - 1;
        iArr[i2] = iArr[i2] + 1;
        return this;
    }

    @Override // io.adjoe.joshi.JsonWriter
    @NotNull
    public final JsonWriter value(@Nullable Number value) throws IOException {
        if (value == null) {
            nullValue();
            return this;
        }
        String string = value.toString();
        if (!getIsLenient() && (Intrinsics.b(string, "-Infinity") || Intrinsics.b(string, "Infinity") || Intrinsics.b(string, "NaN"))) {
            kd4.g(value, "Numeric values must be finite, but was ");
            return null;
        }
        if (this.promoteValueToName) {
            this.promoteValueToName = false;
            name(string);
            return this;
        }
        writeDeferredName();
        beforeValue();
        this.sink.write(string);
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize - 1;
        iArr[i2] = iArr[i2] + 1;
        return this;
    }
}
