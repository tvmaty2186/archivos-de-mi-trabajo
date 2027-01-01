package io.adjoe.joshi;

import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\u0006J\u001f\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"io/adjoe/joshi/StandardJsonAdapters$FLOAT_JSON_ADAPTER$1", "Lio/adjoe/joshi/JsonAdapter;", "", "fromJson", "reader", "Lio/adjoe/joshi/JsonReader;", "(Lio/adjoe/joshi/JsonReader;)Ljava/lang/Float;", "toJson", "", "writer", "Lio/adjoe/joshi/JsonWriter;", "value", "(Lio/adjoe/joshi/JsonWriter;Ljava/lang/Float;)V", "toString", "", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StandardJsonAdapters$FLOAT_JSON_ADAPTER$1 extends JsonAdapter<Float> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.adjoe.joshi.JsonAdapter
    @NotNull
    public final Float fromJson(@NotNull JsonReader reader) {
        reader.getClass();
        float fNextDouble = (float) reader.nextDouble();
        if (reader.getLenient() || !Float.isInfinite(fNextDouble)) {
            return Float.valueOf(fNextDouble);
        }
        throw new JsonDataException("JSON forbids NaN and infinities: " + fNextDouble + " at path " + reader.getPath());
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(@NotNull JsonWriter writer, @Nullable Float value) throws IOException {
        writer.getClass();
        value.getClass();
        writer.value(value);
    }

    @NotNull
    public final String toString() {
        return "JsonAdapter(Float)";
    }
}
