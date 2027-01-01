package io.adjoe.utils.joshi;

import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.JsonReader;
import io.adjoe.joshi.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lio/adjoe/utils/joshi/AnyNumberPreservingFactory;", "Lio/adjoe/joshi/JsonAdapter$Factory;", "()V", "create", "Lio/adjoe/joshi/JsonAdapter;", "type", "Ljava/lang/reflect/Type;", "joshi", "Lio/adjoe/joshi/Joshi;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AnyNumberPreservingFactory implements JsonAdapter.Factory {
    @Override // io.adjoe.joshi.JsonAdapter.Factory
    @Nullable
    public final JsonAdapter<?> create(@NotNull Type type, @NotNull Joshi joshi) {
        type.getClass();
        joshi.getClass();
        if (!Intrinsics.b(type, Object.class)) {
            return null;
        }
        final JsonAdapter jsonAdapterNextAdapter = joshi.nextAdapter(this, type);
        return new JsonAdapter<Object>() { // from class: io.adjoe.utils.joshi.AnyNumberPreservingFactory.create.1
            @Override // io.adjoe.joshi.JsonAdapter
            @Nullable
            public final Object fromJson(@NotNull JsonReader reader) throws IOException {
                reader.getClass();
                if (reader.peek() != JsonReader.Token.NUMBER) {
                    return jsonAdapterNextAdapter.fromJson(reader);
                }
                String strNextString = reader.nextString();
                for (int i2 = 0; i2 < strNextString.length(); i2++) {
                    char cCharAt = strNextString.charAt(i2);
                    if (cCharAt == '.' || cCharAt == 'e' || cCharAt == 'E') {
                        return Double.valueOf(Double.parseDouble(strNextString));
                    }
                }
                Long lW0 = StringsKt.w0(strNextString);
                return lW0 == null ? Double.valueOf(Double.parseDouble(strNextString)) : lW0;
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public final void toJson(@NotNull JsonWriter writer, @Nullable Object value) throws IOException {
                writer.getClass();
                jsonAdapterNextAdapter.toJson(writer, value);
            }
        };
    }
}
