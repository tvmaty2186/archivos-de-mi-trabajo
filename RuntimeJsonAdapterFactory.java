package io.adjoe.joshi;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ij6;
import defpackage.kd4;
import defpackage.xla;
import defpackage.zg0;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u0018*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0018\u0019B\u001d\b\u0002\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001e\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0015\u001a\u00020\tJ$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00042\u0006\u0010\u0017\u001a\u00020\u0006J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0006R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lio/adjoe/joshi/RuntimeJsonAdapterFactory;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/adjoe/joshi/JsonAdapter$Factory;", "baseType", "Ljava/lang/Class;", "labelKey", "", "(Ljava/lang/Class;Ljava/lang/String;)V", "defaultObject", "", "defaultType", "Ljava/lang/reflect/Type;", "labelToObject", "", "labelToType", "create", "Lio/adjoe/joshi/JsonAdapter;", "type", "joshi", "Lio/adjoe/joshi/Joshi;", "registerDefaultSubtype", "subtype", "registerSubtype", "label", "Companion", "RuntimeJsonAdapter", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RuntimeJsonAdapterFactory<T> implements JsonAdapter.Factory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private final Class<T> baseType;

    @Nullable
    private Object defaultObject;

    @Nullable
    private Type defaultType;

    @NotNull
    private final String labelKey;

    @NotNull
    private final Map<String, Object> labelToObject;

    @NotNull
    private final Map<String, Type> labelToType;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u001a\u0010\u0005\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0015\u001a\u00020\u0004H\u0016R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0005\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lio/adjoe/joshi/RuntimeJsonAdapterFactory$RuntimeJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "", "labelKey", "", "labelToAdapter", "", "typeToLabel", "Ljava/lang/reflect/Type;", "objectToLabel", "defaultAdapter", "anyAdapter", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Lio/adjoe/joshi/JsonAdapter;Lio/adjoe/joshi/JsonAdapter;)V", "fromJson", "reader", "Lio/adjoe/joshi/JsonReader;", "toJson", "", "writer", "Lio/adjoe/joshi/JsonWriter;", "value", "toString", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class RuntimeJsonAdapter extends JsonAdapter<Object> {

        @NotNull
        private final JsonAdapter<Object> anyAdapter;

        @Nullable
        private final JsonAdapter<Object> defaultAdapter;

        @NotNull
        private final String labelKey;

        @NotNull
        private final Map<String, JsonAdapter<Object>> labelToAdapter;

        @NotNull
        private final Map<Object, String> objectToLabel;

        @NotNull
        private final Map<Type, String> typeToLabel;

        /* JADX WARN: Multi-variable type inference failed */
        public RuntimeJsonAdapter(@NotNull String str, @NotNull Map<String, ? extends JsonAdapter<Object>> map, @NotNull Map<Type, String> map2, @NotNull Map<Object, String> map3, @Nullable JsonAdapter<Object> jsonAdapter, @NotNull JsonAdapter<Object> jsonAdapter2) {
            str.getClass();
            map.getClass();
            map2.getClass();
            map3.getClass();
            jsonAdapter2.getClass();
            this.labelKey = str;
            this.labelToAdapter = map;
            this.typeToLabel = map2;
            this.objectToLabel = map3;
            this.defaultAdapter = jsonAdapter;
            this.anyAdapter = jsonAdapter2;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0052  */
        /* JADX WARN: Code duplicated, block: B:22:0x0056  */
        /* JADX WARN: Code duplicated, block: B:24:0x006b  */
        @Override // io.adjoe.joshi.JsonAdapter
        @Nullable
        public final Object fromJson(@NotNull JsonReader reader) throws IOException {
            JsonAdapter<Object> jsonAdapter;
            Object obj;
            reader.getClass();
            JsonReader.Token tokenPeek = reader.peek();
            if (tokenPeek != JsonReader.Token.BEGIN_OBJECT) {
                StringBuilder sb = new StringBuilder("Expected BEGIN_OBJECT but was ");
                sb.append(tokenPeek);
                kd4.o(sb, " at path ", reader.getPath());
                return null;
            }
            Object jsonValue = reader.readJsonValue();
            if (jsonValue == null) {
                throw new JsonDataException("Malformed json");
            }
            Map map = jsonValue instanceof Map ? (Map) jsonValue : null;
            if (map == null || (obj = map.get(this.labelKey)) == null) {
                jsonAdapter = this.defaultAdapter;
                if (jsonAdapter == null) {
                    StringBuilder sb2 = new StringBuilder("Missing label for ");
                    sb2.append(this.labelKey);
                    sb2.append(" with no default subType. Value: ");
                    sb2.append(map != null ? map.toString() : null);
                    throw new JsonDataException(sb2.toString());
                }
            } else {
                if (!(obj instanceof String)) {
                    StringBuilder sb3 = new StringBuilder("Label for '");
                    sb3.append(this.labelKey);
                    sb3.append("' must be a string but was ");
                    sb3.append(obj);
                    kd4.o(sb3, ", a ", obj.getClass());
                    return null;
                }
                jsonAdapter = this.labelToAdapter.get(obj);
                if (jsonAdapter == null) {
                    jsonAdapter = this.defaultAdapter;
                    if (jsonAdapter == null) {
                        StringBuilder sb4 = new StringBuilder("Missing label for ");
                        sb4.append(this.labelKey);
                        sb4.append(" with no default subType. Value: ");
                        sb4.append(map != null ? map.toString() : null);
                        throw new JsonDataException(sb4.toString());
                    }
                }
            }
            return jsonAdapter.fromJsonValue(jsonValue);
        }

        @Override // io.adjoe.joshi.JsonAdapter
        public final void toJson(@NotNull JsonWriter writer, @Nullable Object value) throws IOException {
            Map mapC;
            writer.getClass();
            Class<?> superclass = value != null ? value.getClass() : null;
            Map<Type, String> map = this.typeToLabel;
            superclass.getClass();
            String str = map.get(superclass);
            if (str == null) {
                str = this.objectToLabel.get(value);
            }
            while (str == null && superclass != null) {
                superclass = superclass.getSuperclass();
                str = this.typeToLabel.get(superclass);
                if (str == null) {
                    str = this.objectToLabel.get(value);
                }
            }
            if (str == null && this.defaultAdapter == null) {
                StringBuilder sb = new StringBuilder("Expected one of ");
                sb.append(this.typeToLabel.keySet());
                sb.append(" but found ");
                sb.append(value);
                sb.append(", a ");
                kd4.s(sb, value != null ? value.getClass() : null, ". Register this subtype or a default one.");
                return;
            }
            JsonAdapter<Object> jsonAdapter = this.labelToAdapter.get(str);
            if ((jsonAdapter == null && (jsonAdapter = this.defaultAdapter) == null) || (mapC = xla.c(jsonAdapter.toJsonValue(value))) == null) {
                return;
            }
            if (!mapC.containsKey(this.labelKey)) {
                mapC.put(this.labelKey, str);
            }
            this.anyAdapter.toJson(writer, mapC);
        }

        @NotNull
        public final String toString() {
            return ij6.i(')', this.labelKey, new StringBuilder("RuntimeJsonAdapter("));
        }
    }

    private RuntimeJsonAdapterFactory(Class<T> cls, String str) {
        this.baseType = cls;
        this.labelKey = str;
        this.labelToType = new LinkedHashMap();
        this.labelToObject = new LinkedHashMap();
    }

    private static final <T> JsonAdapter<Object> create$createObjectAdapter(Object obj) {
        return new RuntimeJsonAdapterFactory$create$createObjectAdapter$1(obj);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:21:0x00ab  */
    @Override // io.adjoe.joshi.JsonAdapter.Factory
    @Nullable
    public final JsonAdapter<?> create(@NotNull Type type, @NotNull Joshi joshi) {
        JsonAdapter<T> runtimeJsonAdapterFactory$create$createObjectAdapter$1;
        type.getClass();
        joshi.getClass();
        if (!Intrinsics.b(Types.getRawType(type), this.baseType)) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.labelToObject.size() + this.labelToType.size());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(this.labelToType.size());
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(this.labelToObject.size());
        for (Map.Entry<String, Type> entry : this.labelToType.entrySet()) {
            String key = entry.getKey();
            Type value = entry.getValue();
            linkedHashMap2.put(value, key);
            linkedHashMap.put(key, joshi.adapter(value));
        }
        for (Map.Entry<String, Object> entry2 : this.labelToObject.entrySet()) {
            String key2 = entry2.getKey();
            Object value2 = entry2.getValue();
            linkedHashMap3.put(value2, key2);
            linkedHashMap.put(key2, new RuntimeJsonAdapterFactory$create$createObjectAdapter$1(value2));
        }
        String str = this.labelKey;
        Type type2 = this.defaultType;
        if (type2 != null) {
            joshi.getClass();
            JsonAdapter<T> jsonAdapterAdapter = joshi.adapter(type2, null);
            if (jsonAdapterAdapter == null) {
                Object obj = this.defaultObject;
                runtimeJsonAdapterFactory$create$createObjectAdapter$1 = obj != null ? new RuntimeJsonAdapterFactory$create$createObjectAdapter$1(obj) : null;
            } else {
                runtimeJsonAdapterFactory$create$createObjectAdapter$1 = jsonAdapterAdapter;
            }
        } else {
            Object obj2 = this.defaultObject;
            runtimeJsonAdapterFactory$create$createObjectAdapter$1 = obj2 != null ? new RuntimeJsonAdapterFactory$create$createObjectAdapter$1(obj2) : null;
        }
        return new RuntimeJsonAdapter(str, linkedHashMap, linkedHashMap2, linkedHashMap3, runtimeJsonAdapterFactory$create$createObjectAdapter$1, joshi.adapter((Class) Object.class)).nullSafe();
    }

    @NotNull
    public final RuntimeJsonAdapterFactory<T> registerDefaultSubtype(@NotNull Class<? extends T> subtype) {
        subtype.getClass();
        if (this.labelToType.containsValue(subtype)) {
            zg0.p("Subtypes and labels must be unique.");
            return null;
        }
        this.defaultObject = null;
        this.defaultType = subtype;
        return this;
    }

    @NotNull
    public final RuntimeJsonAdapterFactory<T> registerSubtype(@NotNull Class<? extends T> subtype, @NotNull String label) {
        subtype.getClass();
        label.getClass();
        if (this.labelToType.containsKey(label) || this.labelToObject.containsKey(label) || this.labelToType.containsValue(subtype)) {
            zg0.p("Subtypes and labels must be unique.");
            return null;
        }
        this.labelToType.put(label, subtype);
        return this;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lio/adjoe/joshi/RuntimeJsonAdapterFactory$Companion;", "", "()V", "of", "Lio/adjoe/joshi/RuntimeJsonAdapterFactory;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "baseType", "Ljava/lang/Class;", "labelKey", "", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final <T> RuntimeJsonAdapterFactory<T> of(@NotNull Class<T> baseType, @NotNull String labelKey) {
            baseType.getClass();
            labelKey.getClass();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!baseType.equals(Object.class)) {
                return new RuntimeJsonAdapterFactory<>(baseType, labelKey, defaultConstructorMarker);
            }
            zg0.p("The base type must not be Any. Consider using a marker interface.");
            return null;
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ RuntimeJsonAdapterFactory(Class cls, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, str);
    }

    @NotNull
    public final RuntimeJsonAdapterFactory<T> registerDefaultSubtype(@NotNull Object subtype) {
        subtype.getClass();
        if (!this.labelToObject.containsValue(subtype)) {
            this.defaultType = null;
            this.defaultObject = subtype;
            return this;
        }
        zg0.p("Subtypes and labels must be unique.");
        return null;
    }

    @NotNull
    public final RuntimeJsonAdapterFactory<T> registerSubtype(@NotNull Object subtype, @NotNull String label) {
        subtype.getClass();
        label.getClass();
        if (!this.labelToType.containsKey(label) && !this.labelToObject.containsKey(label) && !this.labelToObject.containsValue(subtype)) {
            this.labelToObject.put(label, subtype);
            return this;
        }
        zg0.p("Subtypes and labels must be unique.");
        return null;
    }
}
