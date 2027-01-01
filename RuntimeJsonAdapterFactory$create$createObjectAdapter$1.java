package io.adjoe.joshi;

import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"io/adjoe/joshi/RuntimeJsonAdapterFactory$create$createObjectAdapter$1", "Lio/adjoe/joshi/JsonAdapter;", "", "fromJson", "reader", "Lio/adjoe/joshi/JsonReader;", "toJson", "", "writer", "Lio/adjoe/joshi/JsonWriter;", "value", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RuntimeJsonAdapterFactory$create$createObjectAdapter$1 extends JsonAdapter<Object> {
    final /* synthetic */ Object $value;

    public RuntimeJsonAdapterFactory$create$createObjectAdapter$1(Object obj) {
        this.$value = obj;
    }

    @Override // io.adjoe.joshi.JsonAdapter
    @NotNull
    public final Object fromJson(@NotNull JsonReader reader) {
        reader.getClass();
        return this.$value;
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(@NotNull JsonWriter writer, @Nullable Object value) throws IOException {
        writer.getClass();
        writer.beginObject();
        writer.endObject();
    }
}
