package io.adjoe.utils.joshi;

import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.JsonReader;
import io.adjoe.joshi.JsonWriter;
import io.adjoe.utils.JoshiKt;
import java.io.IOException;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lio/adjoe/utils/joshi/RawJsonAdapterFactory;", "Lio/adjoe/joshi/JsonAdapter$Factory;", "()V", "create", "Lio/adjoe/joshi/JsonAdapter;", "type", "Ljava/lang/reflect/Type;", "joshi", "Lio/adjoe/joshi/Joshi;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RawJsonAdapterFactory implements JsonAdapter.Factory {
    @Override // io.adjoe.joshi.JsonAdapter.Factory
    @Nullable
    public final JsonAdapter<?> create(@NotNull Type type, @NotNull final Joshi joshi) {
        type.getClass();
        joshi.getClass();
        if (!Intrinsics.b(type, RawJson.class)) {
            return null;
        }
        JsonAdapter jsonAdapterAdapter = joshi.adapter(Object.class);
        jsonAdapterAdapter.getClass();
        final JsonAdapter.C30601 c30601 = new JsonAdapter.C30601(jsonAdapterAdapter);
        return new JsonAdapter<RawJson>() { // from class: io.adjoe.utils.joshi.RawJsonAdapterFactory.create.1
            @Override // io.adjoe.joshi.JsonAdapter
            public final /* synthetic */ RawJson fromJson(JsonReader jsonReader) throws IOException {
                String strM691fromJsonC9t6FB8 = m691fromJsonC9t6FB8(jsonReader);
                if (strM691fromJsonC9t6FB8 != null) {
                    return new RawJson(strM691fromJsonC9t6FB8);
                }
                return null;
            }

            @Nullable
            /* JADX INFO: renamed from: fromJson-C9t6FB8, reason: not valid java name */
            public final String m691fromJsonC9t6FB8(@NotNull JsonReader reader) throws IOException {
                reader.getClass();
                Object objFromJson = c30601.fromJson(reader);
                if (objFromJson == null) {
                    return null;
                }
                String json = JoshiKt.toJson(joshi, Object.class, objFromJson);
                json.getClass();
                return json;
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public final /* synthetic */ void toJson(JsonWriter jsonWriter, RawJson rawJson) throws IOException {
                RawJson rawJson2 = rawJson;
                m692toJsonmSB_3FE(jsonWriter, rawJson2 != null ? rawJson2.value : null);
            }

            /* JADX INFO: renamed from: toJson-mSB_3FE, reason: not valid java name */
            public final void m692toJsonmSB_3FE(@NotNull JsonWriter writer, @Nullable String value) throws IOException {
                writer.getClass();
                if (value == null) {
                    writer.nullValue();
                    return;
                }
                Joshi joshi2 = joshi;
                joshi2.getClass();
                c30601.toJson(writer, joshi2.adapter(Object.class, null).fromJson(value));
            }
        };
    }
}
