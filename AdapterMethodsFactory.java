package io.adjoe.joshi;

import com.tapjoy.TJAdUnitConstants;
import defpackage.gha;
import defpackage.kd4;
import defpackage.l2c;
import defpackage.lz;
import defpackage.tb9;
import defpackage.zg0;
import defpackage.zy9;
import io.adjoe.joshi.internal.Util;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0002\r\u000eB!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lio/adjoe/joshi/AdapterMethodsFactory;", "Lio/adjoe/joshi/JsonAdapter$Factory;", "toAdapters", "", "Lio/adjoe/joshi/AdapterMethodsFactory$AdapterMethod;", "fromAdapters", "(Ljava/util/List;Ljava/util/List;)V", "create", "Lio/adjoe/joshi/JsonAdapter;", "type", "Ljava/lang/reflect/Type;", "joshi", "Lio/adjoe/joshi/Joshi;", "AdapterMethod", "Companion", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AdapterMethodsFactory implements JsonAdapter.Factory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private final List<AdapterMethod> fromAdapters;

    @NotNull
    private final List<AdapterMethod> toAdapters;

    /* JADX WARN: Multi-variable type inference failed */
    public AdapterMethodsFactory(@NotNull List<? extends AdapterMethod> list, @NotNull List<? extends AdapterMethod> list2) {
        list.getClass();
        list2.getClass();
        this.toAdapters = list;
        this.fromAdapters = list2;
    }

    @Override // io.adjoe.joshi.JsonAdapter.Factory
    @Nullable
    public final JsonAdapter<?> create(@NotNull final Type type, @NotNull final Joshi joshi) {
        type.getClass();
        joshi.getClass();
        Companion companion = INSTANCE;
        final AdapterMethod adapterMethod = companion.get(this.toAdapters, type);
        final AdapterMethod adapterMethod2 = companion.get(this.fromAdapters, type);
        JsonAdapter jsonAdapterNextAdapter = null;
        if (adapterMethod == null && adapterMethod2 == null) {
            return null;
        }
        if (adapterMethod == null || adapterMethod2 == null) {
            try {
                jsonAdapterNextAdapter = joshi.nextAdapter(this, type);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("No " + (adapterMethod == null ? "@ToJson" : "@FromJson") + " adapter for " + type, e);
            }
        }
        final JsonAdapter jsonAdapter = jsonAdapterNextAdapter;
        if (adapterMethod != null) {
            adapterMethod.bind(joshi, this);
        }
        if (adapterMethod2 != null) {
            adapterMethod2.bind(joshi, this);
        }
        return new JsonAdapter<Object>() { // from class: io.adjoe.joshi.AdapterMethodsFactory.create.1
            @Override // io.adjoe.joshi.JsonAdapter
            @Nullable
            public final Object fromJson(@NotNull JsonReader reader) throws Throwable {
                reader.getClass();
                AdapterMethod adapterMethod3 = adapterMethod2;
                if (adapterMethod3 == null) {
                    return jsonAdapter.fromJson(reader);
                }
                if (!adapterMethod3.getNullable() && reader.peek() == JsonReader.Token.NULL) {
                    reader.nextNull();
                    return null;
                }
                try {
                    return adapterMethod2.fromJson(joshi, reader);
                } catch (InvocationTargetException e2) {
                    Throwable cause = e2.getCause();
                    if (cause instanceof IOException) {
                        throw cause;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(cause);
                    String path = reader.getPath();
                    sb.append(" at ");
                    sb.append(path);
                    throw new JsonDataException(sb.toString(), cause);
                }
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public final void toJson(@NotNull JsonWriter writer, @Nullable Object value) throws Throwable {
                writer.getClass();
                AdapterMethod adapterMethod3 = adapterMethod;
                if (adapterMethod3 == null) {
                    jsonAdapter.toJson(writer, value);
                    return;
                }
                if (!adapterMethod3.getNullable() && value == null) {
                    writer.nullValue();
                    return;
                }
                try {
                    adapterMethod.toJson(joshi, writer, value);
                } catch (InvocationTargetException e2) {
                    Throwable cause = e2.getCause();
                    if (cause instanceof IOException) {
                        throw cause;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(cause);
                    String path = writer.getPath();
                    sb.append(" at ");
                    sb.append(path);
                    throw new JsonDataException(sb.toString(), cause);
                }
            }

            @NotNull
            public final String toString() {
                return "JsonAdapter(" + type + ')';
            }
        };
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J \u0010\b\u001a\u0004\u0018\u00010\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0011\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0001H\u0086\u0002J#\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u0014H\u0002¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0017"}, d2 = {"Lio/adjoe/joshi/AdapterMethodsFactory$Companion;", "", "()V", "fromAdapter", "Lio/adjoe/joshi/AdapterMethodsFactory$AdapterMethod;", "adapter", TJAdUnitConstants.String.METHOD, "Ljava/lang/reflect/Method;", "get", "adapterMethods", "", "type", "Ljava/lang/reflect/Type;", "invoke", "Lio/adjoe/joshi/AdapterMethodsFactory;", "parametersAreJsonAdapters", "", "offset", "", "parameterTypes", "", "(I[Ljava/lang/reflect/Type;)Z", "toAdapter", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final AdapterMethod fromAdapter(final Object adapter, final Method method) {
            method.setAccessible(true);
            final Type genericReturnType = method.getGenericReturnType();
            final Type[] genericParameterTypes = method.getGenericParameterTypes();
            Annotation[][] parameterAnnotations = method.getParameterAnnotations();
            genericParameterTypes.getClass();
            boolean z = genericParameterTypes.length == 0;
            Class cls = Void.TYPE;
            if (!z && Intrinsics.b(genericParameterTypes[0], JsonReader.class) && !Intrinsics.b(genericReturnType, cls) && parametersAreJsonAdapters(1, genericParameterTypes)) {
                final int length = genericParameterTypes.length;
                return new AdapterMethod(genericReturnType, adapter, method, length) { // from class: io.adjoe.joshi.AdapterMethodsFactory$Companion$fromAdapter$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1, genericReturnType, length, adapter, method, true);
                        genericReturnType.getClass();
                    }

                    @Override // io.adjoe.joshi.AdapterMethodsFactory.AdapterMethod
                    @Nullable
                    public final Object fromJson(@NotNull Joshi joshi, @NotNull JsonReader reader) {
                        joshi.getClass();
                        reader.getClass();
                        return invokeMethod(reader);
                    }
                };
            }
            if (genericParameterTypes.length != 1 || Intrinsics.b(genericReturnType, cls)) {
                zg0.p(zy9.c("\n              Unexpected signature for " + method + ".\n              @FromJson method signatures may have one of the following structures:\n                  <any access modifier> R fromJson(JsonReader jsonReader) throws <any>;\n                  <any access modifier> R fromJson(JsonReader jsonReader, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n                  <any access modifier> R fromJson(T value) throws <any>;\n\n            "));
                return null;
            }
            Annotation[] annotationArr = parameterAnnotations[0];
            annotationArr.getClass();
            final boolean hasNullable = Util.getHasNullable(annotationArr);
            final int length2 = genericParameterTypes.length;
            return new AdapterMethod(genericReturnType, adapter, method, hasNullable, genericParameterTypes, length2) { // from class: io.adjoe.joshi.AdapterMethodsFactory$Companion$fromAdapter$2
                final /* synthetic */ Type[] $parameterTypes;
                final /* synthetic */ Type $returnType;
                public JsonAdapter<Object> delegate;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1, genericReturnType, length2, adapter, method, hasNullable);
                    this.$returnType = genericReturnType;
                    this.$parameterTypes = genericParameterTypes;
                    genericReturnType.getClass();
                }

                @Override // io.adjoe.joshi.AdapterMethodsFactory.AdapterMethod
                public final void bind(@NotNull Joshi joshi, @NotNull JsonAdapter.Factory factory) {
                    JsonAdapter<Object> jsonAdapterAdapter;
                    joshi.getClass();
                    factory.getClass();
                    super.bind(joshi, factory);
                    boolean zEquals = Types.equals(this.$parameterTypes[0], this.$returnType);
                    Type[] typeArr = this.$parameterTypes;
                    if (zEquals) {
                        Type type = typeArr[0];
                        type.getClass();
                        jsonAdapterAdapter = joshi.nextAdapter(factory, type);
                    } else {
                        Type type2 = typeArr[0];
                        type2.getClass();
                        jsonAdapterAdapter = joshi.adapter(type2, null);
                    }
                    this.delegate = jsonAdapterAdapter;
                }

                @Override // io.adjoe.joshi.AdapterMethodsFactory.AdapterMethod
                @Nullable
                public final Object fromJson(@NotNull Joshi joshi, @NotNull JsonReader reader) {
                    joshi.getClass();
                    reader.getClass();
                    return invokeMethod(getDelegate().fromJson(reader));
                }

                @NotNull
                public final JsonAdapter<Object> getDelegate() {
                    JsonAdapter<Object> jsonAdapter = this.delegate;
                    if (jsonAdapter != null) {
                        return jsonAdapter;
                    }
                    Intrinsics.h("delegate");
                    throw null;
                }

                public final void setDelegate(@NotNull JsonAdapter<Object> jsonAdapter) {
                    jsonAdapter.getClass();
                    this.delegate = jsonAdapter;
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final AdapterMethod get(List<? extends AdapterMethod> adapterMethods, Type type) {
            for (AdapterMethod adapterMethod : adapterMethods) {
                if (Types.equals(adapterMethod.getType(), type)) {
                    return adapterMethod;
                }
            }
            return null;
        }

        private final boolean parametersAreJsonAdapters(int offset, Type[] parameterTypes) {
            int length = parameterTypes.length;
            while (offset < length) {
                Type type = parameterTypes[offset];
                if (!(type instanceof ParameterizedType) || !Intrinsics.b(((ParameterizedType) type).getRawType(), JsonAdapter.class)) {
                    return false;
                }
                offset++;
            }
            return true;
        }

        private final AdapterMethod toAdapter(final Object adapter, final Method method) {
            method.setAccessible(true);
            final Type genericReturnType = method.getGenericReturnType();
            final Type[] genericParameterTypes = method.getGenericParameterTypes();
            Annotation[][] parameterAnnotations = method.getParameterAnnotations();
            int length = genericParameterTypes.length;
            Class cls = Void.TYPE;
            if (length >= 2 && Intrinsics.b(genericParameterTypes[0], JsonWriter.class) && Intrinsics.b(genericReturnType, cls) && parametersAreJsonAdapters(2, genericParameterTypes)) {
                final Type type = genericParameterTypes[1];
                final int length2 = genericParameterTypes.length;
                return new AdapterMethod(adapter, method, type, length2) { // from class: io.adjoe.joshi.AdapterMethodsFactory$Companion$toAdapter$1
                    {
                        type.getClass();
                    }

                    @Override // io.adjoe.joshi.AdapterMethodsFactory.AdapterMethod
                    public final void toJson(@NotNull Joshi joshi, @NotNull JsonWriter writer, @Nullable Object value) {
                        joshi.getClass();
                        writer.getClass();
                        invokeMethod(writer, value);
                    }
                };
            }
            if (genericParameterTypes.length != 1 || Intrinsics.b(genericReturnType, cls)) {
                zg0.p(zy9.c("\n              Unexpected signature for " + method + ".\n              @ToJson method signatures may have one of the following structures:\n                  <any access modifier> void toJson(JsonWriter writer, T value) throws <any>;\n                  <any access modifier> void toJson(JsonWriter writer, T value, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n                  <any access modifier> R toJson(T value) throws <any>;\n\n            "));
                return null;
            }
            Annotation[] annotationArr = parameterAnnotations[0];
            annotationArr.getClass();
            final boolean hasNullable = Util.getHasNullable(annotationArr);
            final Type type2 = genericParameterTypes[0];
            final int length3 = genericParameterTypes.length;
            return new AdapterMethod(adapter, method, hasNullable, genericParameterTypes, genericReturnType, type2, length3) { // from class: io.adjoe.joshi.AdapterMethodsFactory$Companion$toAdapter$2
                final /* synthetic */ Type[] $parameterTypes;
                final /* synthetic */ Type $returnType;
                private JsonAdapter<Object> delegate;

                {
                    type2.getClass();
                }

                @Override // io.adjoe.joshi.AdapterMethodsFactory.AdapterMethod
                public final void bind(@NotNull Joshi joshi, @NotNull JsonAdapter.Factory factory) {
                    JsonAdapter<Object> jsonAdapterAdapter;
                    joshi.getClass();
                    factory.getClass();
                    super.bind(joshi, factory);
                    boolean zEquals = Types.equals(this.$parameterTypes[0], this.$returnType);
                    Type type3 = this.$returnType;
                    if (zEquals) {
                        type3.getClass();
                        jsonAdapterAdapter = joshi.nextAdapter(factory, type3);
                    } else {
                        type3.getClass();
                        jsonAdapterAdapter = joshi.adapter(type3, null);
                    }
                    this.delegate = jsonAdapterAdapter;
                }

                @Override // io.adjoe.joshi.AdapterMethodsFactory.AdapterMethod
                public final void toJson(@NotNull Joshi joshi, @NotNull JsonWriter writer, @Nullable Object value) throws IOException {
                    joshi.getClass();
                    writer.getClass();
                    JsonAdapter<Object> jsonAdapter = this.delegate;
                    if (jsonAdapter != null) {
                        jsonAdapter.toJson(writer, invokeMethod(value));
                    } else {
                        Intrinsics.h("delegate");
                        throw null;
                    }
                }
            };
        }

        @NotNull
        public final AdapterMethodsFactory invoke(@NotNull Object adapter) {
            adapter.getClass();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = tb9.d(adapter.getClass(), new Function1<Class<Object>, Class<Object>>() { // from class: io.adjoe.joshi.AdapterMethodsFactory$Companion$invoke$classAndSuperclasses$1
                @Override // kotlin.jvm.functions.Function1
                @Nullable
                public final Class<Object> invoke(@NotNull Class<Object> cls) {
                    cls.getClass();
                    return cls.getSuperclass();
                }
            }).iterator();
            while (it.hasNext()) {
                Method[] declaredMethods = ((Class) it.next()).getDeclaredMethods();
                declaredMethods.getClass();
                for (Method method : declaredMethods) {
                    if (method.isAnnotationPresent(ToJson.class)) {
                        AdapterMethod adapter2 = toAdapter(adapter, method);
                        AdapterMethod adapterMethod = get(arrayList, adapter2.getType());
                        if (adapterMethod != null) {
                            StringBuilder sb = new StringBuilder("Conflicting @ToJson methods:\n    ");
                            sb.append(adapterMethod.getMethod());
                            kd4.r(sb, "\n    ", adapter2.getMethod());
                            return null;
                        }
                        arrayList.add(adapter2);
                    }
                    if (method.isAnnotationPresent(FromJson.class)) {
                        AdapterMethod adapterMethodFromAdapter = fromAdapter(adapter, method);
                        AdapterMethod adapterMethod2 = get(arrayList2, adapterMethodFromAdapter.getType());
                        if (adapterMethod2 != null) {
                            StringBuilder sb2 = new StringBuilder("Conflicting @FromJson methods:\n    ");
                            sb2.append(adapterMethod2.getMethod());
                            kd4.r(sb2, "\n    ", adapterMethodFromAdapter.getMethod());
                            return null;
                        }
                        arrayList2.add(adapterMethodFromAdapter);
                    }
                }
            }
            if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
                return new AdapterMethodsFactory(arrayList, arrayList2);
            }
            gha.i("Expected at least one @ToJson or @FromJson method on ".concat(adapter.getClass().getName()));
            return null;
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0001\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!H\u0016J\u0014\u0010\"\u001a\u0004\u0018\u00010\u00012\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u0004J\u001e\u0010\"\u001a\u0004\u0018\u00010\u00012\b\u0010$\u001a\u0004\u0018\u00010\u00012\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u0004J\"\u0010&\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u0016R\u0011\u0010\u0007\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00110\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006*"}, d2 = {"Lio/adjoe/joshi/AdapterMethodsFactory$AdapterMethod;", "", "adaptersOffset", "", "type", "Ljava/lang/reflect/Type;", "parameterCount", "adapter", TJAdUnitConstants.String.METHOD, "Ljava/lang/reflect/Method;", "nullable", "", "(ILjava/lang/reflect/Type;ILjava/lang/Object;Ljava/lang/reflect/Method;Z)V", "getAdapter", "()Ljava/lang/Object;", "jsonAdapters", "", "Lio/adjoe/joshi/JsonAdapter;", "[Lio/adjoe/joshi/JsonAdapter;", "getMethod", "()Ljava/lang/reflect/Method;", "getNullable", "()Z", "getType", "()Ljava/lang/reflect/Type;", "bind", "", "joshi", "Lio/adjoe/joshi/Joshi;", "factory", "Lio/adjoe/joshi/JsonAdapter$Factory;", "fromJson", "reader", "Lio/adjoe/joshi/JsonReader;", "invokeMethod", "arg", "arg0", "arg1", "toJson", "writer", "Lio/adjoe/joshi/JsonWriter;", "value", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class AdapterMethod {

        @NotNull
        private final Object adapter;
        private final int adaptersOffset;

        @NotNull
        private final JsonAdapter<?>[] jsonAdapters;

        @NotNull
        private final Method method;
        private final boolean nullable;

        @NotNull
        private final Type type;

        public AdapterMethod(int i2, @NotNull Type type, int i3, @NotNull Object obj, @NotNull Method method, boolean z) {
            type.getClass();
            obj.getClass();
            method.getClass();
            this.adaptersOffset = i2;
            this.adapter = obj;
            this.method = method;
            this.nullable = z;
            this.type = Util.canonicalize(type);
            this.jsonAdapters = new JsonAdapter[i3 - i2];
        }

        public void bind(@NotNull Joshi joshi, @NotNull JsonAdapter.Factory factory) {
            JsonAdapter<?> jsonAdapterAdapter;
            joshi.getClass();
            factory.getClass();
            if (this.jsonAdapters.length == 0) {
                return;
            }
            Type[] genericParameterTypes = this.method.getGenericParameterTypes();
            int length = genericParameterTypes.length;
            for (int i2 = this.adaptersOffset; i2 < length; i2++) {
                Type type = genericParameterTypes[i2];
                type.getClass();
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                JsonAdapter<?>[] jsonAdapterArr = this.jsonAdapters;
                int i3 = i2 - this.adaptersOffset;
                if (Types.equals(this.type, type2)) {
                    type2.getClass();
                    jsonAdapterAdapter = joshi.nextAdapter(factory, type2);
                } else {
                    type2.getClass();
                    joshi.getClass();
                    jsonAdapterAdapter = joshi.adapter(type2, null);
                }
                jsonAdapterArr[i3] = jsonAdapterAdapter;
            }
        }

        @Nullable
        public Object fromJson(@NotNull Joshi joshi, @NotNull JsonReader reader) {
            joshi.getClass();
            reader.getClass();
            throw new AssertionError();
        }

        @NotNull
        public final Object getAdapter() {
            return this.adapter;
        }

        @NotNull
        public final Method getMethod() {
            return this.method;
        }

        public final boolean getNullable() {
            return this.nullable;
        }

        @NotNull
        public final Type getType() {
            return this.type;
        }

        @Nullable
        public final Object invokeMethod(@Nullable Object arg0, @Nullable Object arg1) {
            JsonAdapter<?>[] jsonAdapterArr = this.jsonAdapters;
            int length = jsonAdapterArr.length + 2;
            Object[] objArr = new Object[length];
            objArr[0] = arg0;
            objArr[1] = arg1;
            lz.g(jsonAdapterArr, 2, objArr, 0, jsonAdapterArr.length);
            try {
                return this.method.invoke(this.adapter, Arrays.copyOf(objArr, length));
            } catch (IllegalAccessException unused) {
                l2c.o();
                return null;
            }
        }

        public void toJson(@NotNull Joshi joshi, @NotNull JsonWriter writer, @Nullable Object value) {
            joshi.getClass();
            writer.getClass();
            throw new AssertionError();
        }

        @Nullable
        public final Object invokeMethod(@Nullable Object arg) {
            JsonAdapter<?>[] jsonAdapterArr = this.jsonAdapters;
            int length = jsonAdapterArr.length + 1;
            Object[] objArr = new Object[length];
            objArr[0] = arg;
            lz.g(jsonAdapterArr, 1, objArr, 0, jsonAdapterArr.length);
            try {
                return this.method.invoke(this.adapter, Arrays.copyOf(objArr, length));
            } catch (IllegalAccessException unused) {
                l2c.o();
                return null;
            }
        }
    }
}
