package io.adjoe.joshi.internal;

import com.google.android.gms.ads.RequestConfiguration;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.JsonDataException;
import io.adjoe.joshi.JsonReader;
import io.adjoe.joshi.JsonWriter;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0002\u0010\u0004J\u0015\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lio/adjoe/joshi/internal/NonNullJsonAdapter;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/adjoe/joshi/JsonAdapter;", "delegate", "(Lio/adjoe/joshi/JsonAdapter;)V", "fromJson", "reader", "Lio/adjoe/joshi/JsonReader;", "(Lio/adjoe/joshi/JsonReader;)Ljava/lang/Object;", "toJson", "", "writer", "Lio/adjoe/joshi/JsonWriter;", "value", "(Lio/adjoe/joshi/JsonWriter;Ljava/lang/Object;)V", "toString", "", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NonNullJsonAdapter<T> extends JsonAdapter<T> {

    @NotNull
    private final JsonAdapter<T> delegate;

    public NonNullJsonAdapter(@NotNull JsonAdapter<T> jsonAdapter) {
        jsonAdapter.getClass();
        this.delegate = jsonAdapter;
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final T fromJson(@NotNull JsonReader reader) {
        reader.getClass();
        if (reader.peek() != JsonReader.Token.NULL) {
            return this.delegate.fromJson(reader);
        }
        throw new JsonDataException("Unexpected null at ".concat(reader.getPath()));
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(@NotNull JsonWriter writer, @Nullable T value) throws IOException {
        writer.getClass();
        if (value == null) {
            throw new JsonDataException("Unexpected null at ".concat(writer.getPath()));
        }
        this.delegate.toJson(writer, value);
    }

    @NotNull
    public final String toString() {
        return this.delegate + ".nonNull()";
    }
}
