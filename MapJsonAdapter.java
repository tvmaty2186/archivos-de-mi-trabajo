package io.adjoe.joshi;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u0017*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u0002H\u0001\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u00040\u0003:\u0001\u0017B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\u001e\u0010\r\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J(\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0018\u00010\u0004H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lio/adjoe/joshi/MapJsonAdapter;", "K", "V", "Lio/adjoe/joshi/JsonAdapter;", "", "joshi", "Lio/adjoe/joshi/Joshi;", "keyType", "Ljava/lang/reflect/Type;", "valueType", "(Lio/adjoe/joshi/Joshi;Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;)V", "keyAdapter", "valueAdapter", "fromJson", "reader", "Lio/adjoe/joshi/JsonReader;", "toJson", "", "writer", "Lio/adjoe/joshi/JsonWriter;", "value", "toString", "", "Factory", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MapJsonAdapter<K, V> extends JsonAdapter<Map<K, ? extends V>> {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private final JsonAdapter<K> keyAdapter;

    @NotNull
    private final JsonAdapter<V> valueAdapter;

    public MapJsonAdapter(@NotNull Joshi joshi, @NotNull Type type, @NotNull Type type2) {
        joshi.getClass();
        type.getClass();
        type2.getClass();
        this.keyAdapter = joshi.adapter(type);
        this.valueAdapter = joshi.adapter(type2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.adjoe.joshi.JsonAdapter
    @NotNull
    public final Map<K, V> fromJson(@NotNull JsonReader reader) throws IOException {
        reader.getClass();
        LinkedHashTreeMap linkedHashTreeMap = new LinkedHashTreeMap(null, 1, 0 == true ? 1 : 0);
        reader.beginObject();
        while (reader.hasNext()) {
            reader.promoteNameToValue();
            K kFromJson = this.keyAdapter.fromJson(reader);
            if (kFromJson == null) {
                throw new JsonDataException("Map key is null at ".concat(reader.getPath()));
            }
            V vFromJson = this.valueAdapter.fromJson(reader);
            Object objPut = linkedHashTreeMap.put(kFromJson, vFromJson);
            if (objPut != null) {
                StringBuilder sb = new StringBuilder("Map key '");
                sb.append(kFromJson);
                String path = reader.getPath();
                sb.append("' has multiple values at path ");
                sb.append(path);
                sb.append(": ");
                sb.append(objPut);
                sb.append(" and ");
                sb.append(vFromJson);
                throw new JsonDataException(sb.toString());
            }
        }
        reader.endObject();
        return linkedHashTreeMap;
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(@NotNull JsonWriter writer, @Nullable Map<K, ? extends V> value) throws IOException {
        writer.getClass();
        writer.beginObject();
        for (Map.Entry<K, ? extends V> entry : value.entrySet()) {
            K key = entry.getKey();
            V value2 = entry.getValue();
            if (key == null) {
                throw new JsonDataException("Map key is null at ".concat(writer.getPath()));
            }
            writer.promoteValueToName();
            this.keyAdapter.toJson(writer, key);
            this.valueAdapter.toJson(writer, value2);
        }
        writer.endObject();
    }

    @NotNull
    public final String toString() {
        return "JsonAdapter(" + this.keyAdapter + '=' + this.valueAdapter + ')';
    }

    /* JADX INFO: renamed from: io.adjoe.joshi.MapJsonAdapter$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lio/adjoe/joshi/MapJsonAdapter$Factory;", "Lio/adjoe/joshi/JsonAdapter$Factory;", "()V", "create", "Lio/adjoe/joshi/JsonAdapter;", "type", "Ljava/lang/reflect/Type;", "joshi", "Lio/adjoe/joshi/Joshi;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements JsonAdapter.Factory {
        private Companion() {
        }

        @Override // io.adjoe.joshi.JsonAdapter.Factory
        @Nullable
        public final JsonAdapter<?> create(@NotNull Type type, @NotNull Joshi joshi) {
            type.getClass();
            joshi.getClass();
            Class<?> rawType = Types.getRawType(type);
            if (!Intrinsics.b(rawType, Map.class)) {
                return null;
            }
            Type[] typeArrMapKeyAndValueTypes = Types.mapKeyAndValueTypes(type, rawType);
            return new MapJsonAdapter(joshi, typeArrMapKeyAndValueTypes[0], typeArrMapKeyAndValueTypes[1]).nullSafe();
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }
}
