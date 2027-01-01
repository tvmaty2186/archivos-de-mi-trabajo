package io.adjoe.joshi;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.dv9;
import defpackage.zg0;
import io.adjoe.joshi.internal.NonNullJsonAdapter;
import io.adjoe.joshi.internal.NullSafeJsonAdapter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\"B\u0005¢\u0006\u0002\u0010\u0003J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\u0017\u0010\b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\nH&¢\u0006\u0002\u0010\u000bJ\u0015\u0010\b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0017\u0010\b\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u0017\u0010\u0011\u001a\u0004\u0018\u00018\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0014\u001a\u00020\u000fJ\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\u0015\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u001aJ\u001f\u0010\u0019\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u001eJ\u001d\u0010\u0019\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001f2\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010 J\u0017\u0010!\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006¨\u0006#"}, d2 = {"Lio/adjoe/joshi/JsonAdapter;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "()V", "isLenient", "", "()Z", "failOnUnknown", "fromJson", "reader", "Lio/adjoe/joshi/JsonReader;", "(Lio/adjoe/joshi/JsonReader;)Ljava/lang/Object;", "Ljava/io/Reader;", "(Ljava/io/Reader;)Ljava/lang/Object;", "string", "", "(Ljava/lang/String;)Ljava/lang/Object;", "fromJsonValue", "value", "(Ljava/lang/Object;)Ljava/lang/Object;", "indent", "lenient", "nonNull", "nullSafe", "serializeNulls", "toJson", "(Ljava/lang/Object;)Ljava/lang/String;", "", "writer", "Lio/adjoe/joshi/JsonWriter;", "(Lio/adjoe/joshi/JsonWriter;Ljava/lang/Object;)V", "Ljava/io/Writer;", "(Ljava/io/Writer;Ljava/lang/Object;)V", "toJsonValue", "Factory", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class JsonAdapter<T> {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lio/adjoe/joshi/JsonAdapter$Factory;", "", "create", "Lio/adjoe/joshi/JsonAdapter;", "type", "Ljava/lang/reflect/Type;", "joshi", "Lio/adjoe/joshi/Joshi;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Factory {
        @Nullable
        JsonAdapter<?> create(@NotNull Type type, @NotNull Joshi joshi);
    }

    /* JADX INFO: renamed from: io.adjoe.joshi.JsonAdapter$lenient$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0004\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"io/adjoe/joshi/JsonAdapter$lenient$1", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/joshi/JsonReader;", "reader", "fromJson", "(Lio/adjoe/joshi/JsonReader;)Ljava/lang/Object;", "Lio/adjoe/joshi/JsonWriter;", "writer", "value", "", "toJson", "(Lio/adjoe/joshi/JsonWriter;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C30601 extends JsonAdapter<T> {
        final /* synthetic */ JsonAdapter<T> $delegate;

        public C30601(JsonAdapter<T> jsonAdapter) {
            this.$delegate = jsonAdapter;
        }

        @Override // io.adjoe.joshi.JsonAdapter
        @Nullable
        public final T fromJson(@NotNull JsonReader reader) {
            reader.getClass();
            boolean zIsLenient = reader.getLenient();
            reader.setLenient(true);
            try {
                return this.$delegate.fromJson(reader);
            } finally {
                reader.setLenient(zIsLenient);
            }
        }

        @Override // io.adjoe.joshi.JsonAdapter
        public final void toJson(@NotNull JsonWriter writer, @Nullable T value) {
            writer.getClass();
            boolean zIsLenient = writer.getIsLenient();
            writer.setLenient(true);
            try {
                this.$delegate.toJson(writer, value);
            } finally {
                writer.setLenient(zIsLenient);
            }
        }

        @NotNull
        public final String toString() {
            return this.$delegate + ".lenient()";
        }
    }

    @NotNull
    public final JsonAdapter<T> failOnUnknown() {
        return new JsonAdapter<T>(this) { // from class: io.adjoe.joshi.JsonAdapter.failOnUnknown.1
            final /* synthetic */ JsonAdapter<T> $delegate;

            {
                this.$delegate = this;
            }

            @Override // io.adjoe.joshi.JsonAdapter
            @Nullable
            public final T fromJson(@NotNull JsonReader reader) {
                reader.getClass();
                boolean zFailOnUnknown = reader.getFailOnUnknown();
                reader.setFailOnUnknown(true);
                try {
                    return this.$delegate.fromJson(reader);
                } finally {
                    reader.setFailOnUnknown(zFailOnUnknown);
                }
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public final boolean isLenient() {
                return this.$delegate.isLenient();
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public final void toJson(@NotNull JsonWriter writer, @Nullable T value) throws IOException {
                writer.getClass();
                this.$delegate.toJson(writer, value);
            }

            @NotNull
            public final String toString() {
                return this.$delegate + ".failOnUnknown()";
            }
        };
    }

    @Nullable
    public abstract T fromJson(@NotNull JsonReader reader) throws IOException;

    @Nullable
    public final T fromJson(@NotNull String string) throws IOException {
        string.getClass();
        JsonReader.Companion companion = JsonReader.INSTANCE;
        StringReader stringReader = new StringReader(string);
        companion.getClass();
        JsonUtf8Reader jsonUtf8Reader = new JsonUtf8Reader(stringReader);
        T tFromJson = fromJson(jsonUtf8Reader);
        if (isLenient() || jsonUtf8Reader.peek() == JsonReader.Token.END_DOCUMENT) {
            return tFromJson;
        }
        throw new JsonDataException("JSON document was not fully consumed.");
    }

    @Nullable
    public final T fromJsonValue(@Nullable Object value) {
        try {
            return fromJson(new JsonValueReader(value));
        } catch (IOException e) {
            zg0.o(e);
            return null;
        }
    }

    @NotNull
    public final JsonAdapter<T> indent(@NotNull final String indent) {
        indent.getClass();
        return new JsonAdapter<T>(this) { // from class: io.adjoe.joshi.JsonAdapter.indent.1
            final /* synthetic */ JsonAdapter<T> $delegate;

            {
                this.$delegate = this;
            }

            @Override // io.adjoe.joshi.JsonAdapter
            @Nullable
            public final T fromJson(@NotNull JsonReader reader) {
                reader.getClass();
                return this.$delegate.fromJson(reader);
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public final boolean isLenient() {
                return this.$delegate.isLenient();
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public final void toJson(@NotNull JsonWriter writer, @Nullable T value) {
                writer.getClass();
                String indent2 = writer.getIndent();
                writer.setIndent(indent);
                try {
                    this.$delegate.toJson(writer, value);
                } finally {
                    writer.setIndent(indent2);
                }
            }

            @NotNull
            public final String toString() {
                StringBuilder sb = new StringBuilder();
                sb.append(this.$delegate);
                sb.append(".indent(\"");
                return dv9.l(sb, indent, "\")");
            }
        };
    }

    public boolean isLenient() {
        return this instanceof C30601;
    }

    @NotNull
    public final JsonAdapter<T> lenient() {
        return new C30601(this);
    }

    @NotNull
    public final JsonAdapter<T> nonNull() {
        return this instanceof NonNullJsonAdapter ? this : new NonNullJsonAdapter(this);
    }

    @NotNull
    public final JsonAdapter<T> nullSafe() {
        return this instanceof NullSafeJsonAdapter ? this : new NullSafeJsonAdapter(this);
    }

    @NotNull
    public final JsonAdapter<T> serializeNulls() {
        return new JsonAdapter<T>(this) { // from class: io.adjoe.joshi.JsonAdapter.serializeNulls.1
            final /* synthetic */ JsonAdapter<T> $delegate;

            {
                this.$delegate = this;
            }

            @Override // io.adjoe.joshi.JsonAdapter
            @Nullable
            public final T fromJson(@NotNull JsonReader reader) {
                reader.getClass();
                return this.$delegate.fromJson(reader);
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public final boolean isLenient() {
                return this.$delegate.isLenient();
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public final void toJson(@NotNull JsonWriter writer, @Nullable T value) {
                writer.getClass();
                boolean serializeNulls = writer.getSerializeNulls();
                writer.setSerializeNulls(true);
                try {
                    this.$delegate.toJson(writer, value);
                } finally {
                    writer.setSerializeNulls(serializeNulls);
                }
            }

            @NotNull
            public final String toString() {
                return this.$delegate + ".serializeNulls()";
            }
        };
    }

    @NotNull
    public final String toJson(@Nullable T value) {
        StringWriter stringWriter = new StringWriter();
        try {
            toJson(stringWriter, value);
            String string = stringWriter.toString();
            string.getClass();
            return string;
        } catch (IOException e) {
            zg0.o(e);
            return null;
        }
    }

    public abstract void toJson(@NotNull JsonWriter writer, @Nullable T value) throws IOException;

    @Nullable
    public final Object toJsonValue(@Nullable T value) {
        JsonValueWriter jsonValueWriter = new JsonValueWriter();
        try {
            toJson(jsonValueWriter, value);
            return jsonValueWriter.root();
        } catch (IOException e) {
            zg0.o(e);
            return null;
        }
    }

    public final void toJson(@NotNull Writer writer, @Nullable T value) throws IOException {
        writer.getClass();
        JsonWriter.INSTANCE.getClass();
        toJson(new JsonUtf8Writer(writer), value);
    }

    @Nullable
    public final T fromJson(@NotNull Reader reader) throws IOException {
        reader.getClass();
        JsonReader.INSTANCE.getClass();
        return fromJson(new JsonUtf8Reader(reader));
    }
}
