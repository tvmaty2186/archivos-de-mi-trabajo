package io.adjoe.joshi;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.gha;
import defpackage.gx8;
import defpackage.kd4;
import defpackage.l2c;
import defpackage.zg0;
import io.adjoe.joshi.internal.Util;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001a*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002\u001a\u001bB+\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0006¢\u0006\u0002\u0010\tJ\u0015\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\u0007H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lio/adjoe/joshi/ClassJsonAdapter;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/adjoe/joshi/JsonAdapter;", "classFactory", "Lio/adjoe/joshi/ClassFactory;", "fieldsMap", "", "", "Lio/adjoe/joshi/ClassJsonAdapter$FieldBinding;", "(Lio/adjoe/joshi/ClassFactory;Ljava/util/Map;)V", "fieldsArray", "", "[Lio/adjoe/joshi/ClassJsonAdapter$FieldBinding;", "options", "Lio/adjoe/joshi/JsonReader$Options;", "fromJson", "reader", "Lio/adjoe/joshi/JsonReader;", "(Lio/adjoe/joshi/JsonReader;)Ljava/lang/Object;", "toJson", "", "writer", "Lio/adjoe/joshi/JsonWriter;", "value", "(Lio/adjoe/joshi/JsonWriter;Ljava/lang/Object;)V", "toString", "Factory", "FieldBinding", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ClassJsonAdapter<T> extends JsonAdapter<T> {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private final ClassFactory<T> classFactory;

    @NotNull
    private final FieldBinding<?>[] fieldsArray;

    @NotNull
    private final JsonReader.Options options;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0002\u0010\tJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lio/adjoe/joshi/ClassJsonAdapter$FieldBinding;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "name", "", "field", "Ljava/lang/reflect/Field;", "adapter", "Lio/adjoe/joshi/JsonAdapter;", "(Ljava/lang/String;Ljava/lang/reflect/Field;Lio/adjoe/joshi/JsonAdapter;)V", "getAdapter", "()Lio/adjoe/joshi/JsonAdapter;", "getField", "()Ljava/lang/reflect/Field;", "getName", "()Ljava/lang/String;", "read", "", "reader", "Lio/adjoe/joshi/JsonReader;", "value", "write", "writer", "Lio/adjoe/joshi/JsonWriter;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class FieldBinding<T> {

        @NotNull
        private final JsonAdapter<T> adapter;

        @NotNull
        private final Field field;

        @NotNull
        private final String name;

        public FieldBinding(@NotNull String str, @NotNull Field field, @NotNull JsonAdapter<T> jsonAdapter) {
            str.getClass();
            field.getClass();
            jsonAdapter.getClass();
            this.name = str;
            this.field = field;
            this.adapter = jsonAdapter;
        }

        @NotNull
        public final JsonAdapter<T> getAdapter() {
            return this.adapter;
        }

        @NotNull
        public final Field getField() {
            return this.field;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final void read(@NotNull JsonReader reader, @Nullable Object value) throws IllegalAccessException, IOException {
            reader.getClass();
            this.field.set(value, this.adapter.fromJson(reader));
        }

        public final void write(@NotNull JsonWriter writer, @Nullable Object value) throws IllegalAccessException, IOException {
            writer.getClass();
            this.adapter.toJson(writer, (T) this.field.get(value));
        }
    }

    public ClassJsonAdapter(@NotNull ClassFactory<T> classFactory, @NotNull Map<String, ? extends FieldBinding<?>> map) {
        classFactory.getClass();
        map.getClass();
        this.classFactory = classFactory;
        this.fieldsArray = (FieldBinding[]) map.values().toArray(new FieldBinding[0]);
        JsonReader.Options.Companion companion = JsonReader.Options.INSTANCE;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        this.options = companion.of((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final T fromJson(@NotNull JsonReader reader) throws IOException {
        reader.getClass();
        try {
            T tNewInstance = this.classFactory.newInstance();
            try {
                reader.beginObject();
                while (reader.hasNext()) {
                    int iSelectName = reader.selectName(this.options);
                    if (iSelectName == -1) {
                        reader.skipName();
                        reader.skipValue();
                    } else {
                        this.fieldsArray[iSelectName].read(reader, tNewInstance);
                    }
                }
                reader.endObject();
                return tNewInstance;
            } catch (IllegalAccessException unused) {
                l2c.o();
                return null;
            }
        } catch (IllegalAccessException unused2) {
            l2c.o();
            return null;
        } catch (InstantiationException e) {
            kd4.k(e);
            return null;
        } catch (InvocationTargetException e2) {
            Util.rethrowCause(e2);
            throw null;
        }
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(@NotNull JsonWriter writer, @Nullable T value) throws IOException {
        writer.getClass();
        try {
            writer.beginObject();
            for (FieldBinding<?> fieldBinding : this.fieldsArray) {
                writer.name(fieldBinding.getName());
                fieldBinding.write(writer, value);
            }
            writer.endObject();
        } catch (IllegalAccessException unused) {
            l2c.o();
        }
    }

    @NotNull
    public final String toString() {
        return "JsonAdapter(" + this.classFactory + ')';
    }

    /* JADX INFO: renamed from: io.adjoe.joshi.ClassJsonAdapter$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J0\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\fH\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\n*\u00020\u00062\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002¨\u0006\u0017"}, d2 = {"Lio/adjoe/joshi/ClassJsonAdapter$Factory;", "Lio/adjoe/joshi/JsonAdapter$Factory;", "()V", "create", "Lio/adjoe/joshi/JsonAdapter;", "type", "Ljava/lang/reflect/Type;", "joshi", "Lio/adjoe/joshi/Joshi;", "createFieldBindings", "", "fieldBindings", "", "", "Lio/adjoe/joshi/ClassJsonAdapter$FieldBinding;", "includeField", "", "platformType", "modifiers", "", "throwIfIsCollectionClass", "collectionInterface", "Ljava/lang/Class;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements JsonAdapter.Factory {
        private Companion() {
        }

        private final void createFieldBindings(Joshi joshi, Type type, Map<String, FieldBinding<?>> fieldBindings) {
            Json json;
            Class<?> rawType = _JoshiKotlinTypesExtensionsKt.getRawType(type);
            boolean zIsPlatformType = Util.isPlatformType(rawType);
            Field[] declaredFields = rawType.getDeclaredFields();
            declaredFields.getClass();
            for (Field field : declaredFields) {
                if (includeField(zIsPlatformType, field.getModifiers()) && ((json = (Json) field.getAnnotation(Json.class)) == null || !json.ignore())) {
                    Type genericType = field.getGenericType();
                    genericType.getClass();
                    Type typeResolve = Util.resolve(genericType, type, rawType);
                    String name = field.getName();
                    JsonAdapter<T> jsonAdapterAdapter = joshi.adapter(typeResolve, name);
                    field.setAccessible(true);
                    name.getClass();
                    String strJsonName = Util.jsonName(json, name);
                    FieldBinding<?> fieldBinding = new FieldBinding<>(strJsonName, field, jsonAdapterAdapter);
                    FieldBinding<?> fieldBindingPut = fieldBindings.put(strJsonName, fieldBinding);
                    if (fieldBindingPut != null) {
                        StringBuilder sb = new StringBuilder("Conflicting fields:\n    ");
                        sb.append(fieldBindingPut.getField());
                        kd4.r(sb, "\n    ", fieldBinding.getField());
                        return;
                    }
                }
            }
        }

        private final boolean includeField(boolean platformType, int modifiers) {
            if (Modifier.isStatic(modifiers) || Modifier.isTransient(modifiers)) {
                return false;
            }
            return Modifier.isPublic(modifiers) || Modifier.isProtected(modifiers) || !platformType;
        }

        private final void throwIfIsCollectionClass(Type type, Class<?> cls) {
            if (cls.isAssignableFrom(_JoshiKotlinTypesExtensionsKt.getRawType(type))) {
                StringBuilder sb = new StringBuilder("No JsonAdapter for ");
                sb.append(type);
                String simpleName = cls.getSimpleName();
                String simpleName2 = Types.getRawType(type).getSimpleName();
                sb.append(", you should probably use ");
                sb.append(simpleName);
                sb.append(" instead of ");
                sb.append(simpleName2);
                sb.append(" (Joshi only supports the collection interfaces by default) or else register a custom JsonAdapter.");
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }

        @Override // io.adjoe.joshi.JsonAdapter.Factory
        @Nullable
        public final JsonAdapter<?> create(@NotNull Type type, @NotNull Joshi joshi) {
            type.getClass();
            joshi.getClass();
            if ((type instanceof Class) || (type instanceof ParameterizedType)) {
                Class<?> rawType = Types.getRawType(type);
                if (!rawType.isInterface() && !rawType.isEnum()) {
                    if (Util.isPlatformType(rawType)) {
                        throwIfIsCollectionClass(type, List.class);
                        throwIfIsCollectionClass(type, Set.class);
                        throwIfIsCollectionClass(type, Map.class);
                        throwIfIsCollectionClass(type, Collection.class);
                        StringBuilder sb = new StringBuilder();
                        sb.append("Platform " + rawType);
                        if (type instanceof ParameterizedType) {
                            sb.append(" in " + type);
                        }
                        zg0.p(sb.toString().concat(" requires explicit JsonAdapter to be registered"));
                        return null;
                    }
                    if (!rawType.isAnonymousClass()) {
                        if (rawType.isLocalClass()) {
                            gha.i("Cannot serialize local class ".concat(rawType.getName()));
                            return null;
                        }
                        if (rawType.getEnclosingClass() != null && !Modifier.isStatic(rawType.getModifiers())) {
                            gha.i("Cannot serialize non-static nested class ".concat(rawType.getName()));
                            return null;
                        }
                        if (Modifier.isAbstract(rawType.getModifiers())) {
                            gha.i("Cannot serialize abstract class ".concat(rawType.getName()));
                            return null;
                        }
                        if (Util.isKotlin(rawType)) {
                            gx8.l("Cannot serialize Kotlin type ", rawType.getName(), ". Reflective serialization of Kotlin classes without using kotlin-reflect has undefined and unexpected behavior. Please use code gen from the kotlin-codegen artifact.");
                            return null;
                        }
                        ClassFactory<T> classFactory = ClassFactory.INSTANCE.get(rawType);
                        TreeMap treeMap = new TreeMap();
                        b.n(treeMap, new Pair[0]);
                        while (!Intrinsics.b(type, Object.class)) {
                            createFieldBindings(joshi, type, treeMap);
                            type = Types.getGenericSuperclass(type);
                        }
                        return new ClassJsonAdapter(classFactory, treeMap).nullSafe();
                    }
                    gha.i("Cannot serialize anonymous class ".concat(rawType.getName()));
                }
            }
            return null;
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }
}
