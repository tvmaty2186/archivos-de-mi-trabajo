package io.adjoe.joshi.internal;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.do3;
import defpackage.dv9;
import defpackage.gha;
import defpackage.gx8;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.oz;
import defpackage.zg0;
import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.JsonClass;
import io.adjoe.joshi.JsonDataException;
import io.adjoe.joshi.JsonReader;
import io.adjoe.joshi.Types;
import io.adjoe.joshi._JoshiKotlinTypesExtensionsKt;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\u001a9\u0010\u001c\u001a\u00020\u001d\"\b\b\u0000\u0010\u001e*\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u0001H\u001e2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u0002H\u001e\u0012\u0004\u0012\u00020\u00160!H\u0080\bø\u0001\u0000¢\u0006\u0002\u0010\"\u001a\u001a\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\n\u0010$\u001a\u0006\u0012\u0002\b\u00030%H\u0000\u001a(\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\n\u0010(\u001a\u0006\u0012\u0002\b\u00030\u00012\n\u0010)\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0000\u001a\u001e\u0010*\u001a\u0002H\u001e\"\u0004\b\u0000\u0010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u0001H\u001eH\u0080\b¢\u0006\u0002\u0010+\u001a+\u0010,\u001a\u00020\u001d\"\u0004\b\u0000\u0010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u0001H\u001eH\u0080\b\u0082\u0002\n\n\b\b\u0000\u001a\u0004\b\u0003\u0010\u0001¢\u0006\u0002\u0010-\u001a\"\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\r2\b\u00101\u001a\u0004\u0018\u00010\r2\u0006\u00102\u001a\u000203\u001a(\u00104\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\n\u00105\u001a\u0006\u0012\u0002\b\u00030\u00012\n\u00106\u001a\u0006\u0012\u0002\b\u00030%H\u0000\u001a\u0018\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u0004H\u0000\u001a\u001e\u0010:\u001a\u00020/2\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u000203\u001a\u001e\u0010;\u001a\b\u0012\u0004\u0012\u0002H\u001e0\u0001\"\u0004\b\u0000\u0010\u001e*\b\u0012\u0004\u0012\u0002H\u001e0\u0001H\u0001\u001a\f\u0010<\u001a\u00020\u0004*\u00020\u0004H\u0000\u001a\f\u0010=\u001a\u00020\u001d*\u00020\u0004H\u0000\u001a\u001e\u0010>\u001a\b\u0012\u0004\u0012\u0002H\u001e0?\"\u0004\b\u0000\u0010\u001e*\b\u0012\u0004\u0012\u0002H\u001e0\u0001H\u0002\u001a$\u0010@\u001a\b\u0012\u0002\b\u0003\u0018\u00010A*\u00020B2\u0006\u0010C\u001a\u00020\u00042\n\u0010D\u001a\u0006\u0012\u0002\b\u00030\u0001\u001a\u0016\u00101\u001a\u00020\r*\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020\rH\u0000\u001a\u0012\u00101\u001a\u00020\r*\u00020G2\u0006\u0010F\u001a\u00020\r\u001a\u001e\u0010H\u001a\b\u0012\u0004\u0012\u0002H\u001e0?\"\u0004\b\u0000\u0010\u001e*\b\u0012\u0004\u0012\u0002H\u001e0\u0001H\u0000\u001a\f\u0010I\u001a\u00020\u0004*\u00020\u0004H\u0000\u001a\u001e\u0010J\u001a\u00020\u0004*\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\n\u00105\u001a\u0006\u0012\u0002\b\u00030\u0001\u001a2\u0010J\u001a\u00020\u0004*\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\n\u00105\u001a\u0006\u0012\u0002\b\u00030\u00012\u0010\u0010K\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030%0LH\u0002\u001a\u0010\u0010M\u001a\u00060Nj\u0002`O*\u00020PH\u0000\u001a\u001a\u0010Q\u001a\u00020\r*\u00020\u00042\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00070SH\u0000\u001a\f\u0010T\u001a\u00020\r*\u00020\u0004H\u0000\"\u0016\u0010\u0000\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0081\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u001e\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u0001X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\t\"\"\u0010\n\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u001e\u0010\u0010\u001a\u00020\u0011*\b\u0012\u0004\u0012\u00020\u00070\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u0014\u001a\u00020\u0015*\u0004\u0018\u00010\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u001c\u0010\u0019\u001a\u00020\u0011*\u0006\u0012\u0002\b\u00030\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\"\u0019\u0010\u001b\u001a\u00020\u0011*\u0006\u0012\u0002\b\u00030\u00018F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001a\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006U"}, d2 = {"DEFAULT_CONSTRUCTOR_MARKER", "Ljava/lang/Class;", "EMPTY_TYPE_ARRAY", "", "Ljava/lang/reflect/Type;", "[Ljava/lang/reflect/Type;", "METADATA", "", "getMETADATA$annotations", "()V", "PRIMITIVE_TO_WRAPPER_TYPE", "", "kotlinMetadataClassName", "", "getKotlinMetadataClassName", "()Ljava/lang/String;", "hasNullable", "", "getHasNullable", "([Ljava/lang/annotation/Annotation;)Z", "hashCodeOrZero", "", "", "getHashCodeOrZero", "(Ljava/lang/Object;)I", "isKotlin", "(Ljava/lang/Class;)Z", "isPlatformType", "checkNull", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "value", "lazyMessage", "Lkotlin/Function1;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "declaringClassOf", "typeVariable", "Ljava/lang/reflect/TypeVariable;", "getGenericSupertype", "context", "rawTypeInitial", "toResolve", "knownNotNull", "(Ljava/lang/Object;)Ljava/lang/Object;", "markNotNull", "(Ljava/lang/Object;)V", "missingProperty", "Lio/adjoe/joshi/JsonDataException;", "propertyName", "jsonName", "reader", "Lio/adjoe/joshi/JsonReader;", "resolveTypeVariable", "contextRawType", "unknown", "typesMatch", "pattern", "candidate", "unexpectedNull", "boxIfPrimitive", "canonicalize", "checkNotPrimitive", "findConstructor", "Ljava/lang/reflect/Constructor;", "generatedAdapter", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/joshi/Joshi;", "type", "rawType", "Lio/adjoe/joshi/Json;", "declaredName", "Ljava/lang/reflect/AnnotatedElement;", "lookupDefaultsConstructor", "removeSubtypeWildcard", "resolve", "visitedTypeVariables", "", "rethrowCause", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Ljava/lang/reflect/InvocationTargetException;", "toStringWithAnnotations", "annotations", "", "typeToString", "core"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class Util {

    @Nullable
    public static final Class<?> DEFAULT_CONSTRUCTOR_MARKER;

    @NotNull
    public static final Type[] EMPTY_TYPE_ARRAY = new Type[0];

    @Nullable
    private static final Class<? extends Annotation> METADATA;

    @NotNull
    private static final Map<Class<?>, Class<?>> PRIMITIVE_TO_WRAPPER_TYPE;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Class<? extends Annotation> cls;
        try {
            cls = Class.forName(getKotlinMetadataClassName());
        } catch (ClassNotFoundException unused) {
            cls = 0;
        }
        METADATA = cls;
        DEFAULT_CONSTRUCTOR_MARKER = DefaultConstructorMarker.class;
        MapBuilder mapBuilder = new MapBuilder(16);
        Class cls2 = Boolean.TYPE;
        mapBuilder.put(cls2, cls2);
        Class cls3 = Byte.TYPE;
        mapBuilder.put(cls3, cls3);
        Class cls4 = Character.TYPE;
        mapBuilder.put(cls4, cls4);
        Class cls5 = Double.TYPE;
        mapBuilder.put(cls5, cls5);
        Class cls6 = Float.TYPE;
        mapBuilder.put(cls6, cls6);
        Class cls7 = Integer.TYPE;
        mapBuilder.put(cls7, cls7);
        Class cls8 = Long.TYPE;
        mapBuilder.put(cls8, cls8);
        Class cls9 = Short.TYPE;
        mapBuilder.put(cls9, cls9);
        Class cls10 = Void.TYPE;
        cls10.getClass();
        mapBuilder.put(cls10, Void.class);
        PRIMITIVE_TO_WRAPPER_TYPE = mapBuilder.build();
    }

    @NotNull
    public static final <T> Class<T> boxIfPrimitive(@NotNull Class<T> cls) {
        cls.getClass();
        Class<T> cls2 = (Class) PRIMITIVE_TO_WRAPPER_TYPE.get(cls);
        return cls2 == null ? cls : cls2;
    }

    @NotNull
    public static final Type canonicalize(@NotNull Type type) {
        type.getClass();
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (!cls.isArray()) {
                return type;
            }
            GenericArrayTypeImpl.Companion companion = GenericArrayTypeImpl.INSTANCE;
            Class<?> componentType = cls.getComponentType();
            componentType.getClass();
            return companion.create(canonicalize(componentType));
        }
        if (type instanceof ParameterizedType) {
            if (type instanceof ParameterizedTypeImpl) {
                return type;
            }
            ParameterizedTypeImpl.Companion companion2 = ParameterizedTypeImpl.INSTANCE;
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type ownerType = parameterizedType.getOwnerType();
            Type rawType = parameterizedType.getRawType();
            rawType.getClass();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            actualTypeArguments.getClass();
            return companion2.create(ownerType, rawType, (Type[]) Arrays.copyOf(actualTypeArguments, actualTypeArguments.length));
        }
        if (type instanceof GenericArrayType) {
            if (type instanceof GenericArrayTypeImpl) {
                return type;
            }
            GenericArrayTypeImpl.Companion companion3 = GenericArrayTypeImpl.INSTANCE;
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            genericComponentType.getClass();
            return companion3.create(genericComponentType);
        }
        if (!(type instanceof WildcardType) || (type instanceof WildcardTypeImpl)) {
            return type;
        }
        WildcardTypeImpl.Companion companion4 = WildcardTypeImpl.INSTANCE;
        WildcardType wildcardType = (WildcardType) type;
        Type[] upperBounds = wildcardType.getUpperBounds();
        upperBounds.getClass();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        lowerBounds.getClass();
        return companion4.create(upperBounds, lowerBounds);
    }

    public static final void checkNotPrimitive(@NotNull Type type) {
        type.getClass();
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            gx8.l("Unexpected primitive ", type, ". Use the boxed type.");
        }
    }

    public static final <T> void checkNull(@Nullable T t, @NotNull Function1<? super T, ? extends Object> function1) {
        function1.getClass();
        if (t == null) {
            return;
        }
        zg0.u(function1.invoke(t));
    }

    @Nullable
    public static final Class<?> declaringClassOf(@NotNull TypeVariable<?> typeVariable) {
        typeVariable.getClass();
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    private static final <T> Constructor<T> findConstructor(Class<T> cls) {
        Object[] declaredConstructors = cls.getDeclaredConstructors();
        declaredConstructors.getClass();
        for (Object obj : declaredConstructors) {
            Constructor<T> constructor = (Constructor<T>) obj;
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            parameterTypes.getClass();
            if (!(parameterTypes.length == 0) && Intrinsics.b(parameterTypes[parameterTypes.length - 1], DEFAULT_CONSTRUCTOR_MARKER)) {
                return constructor;
            }
        }
        j2b.h(ij6.m(cls, "No defaults constructor found for "));
        return null;
    }

    @Nullable
    public static final JsonAdapter<?> generatedAdapter(@NotNull Joshi joshi, @NotNull Type type, @NotNull Class<?> cls) {
        Class<?> cls2;
        Constructor<?> declaredConstructor;
        Object[] objArr;
        joshi.getClass();
        type.getClass();
        cls.getClass();
        JsonClass jsonClass = (JsonClass) cls.getAnnotation(JsonClass.class);
        if (jsonClass != null && jsonClass.generateAdapter()) {
            try {
                try {
                    cls2 = Class.forName(Types.generatedJsonAdapterName(cls.getName()), true, cls.getClassLoader());
                    cls2.getClass();
                    try {
                        if (type instanceof ParameterizedType) {
                            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                            try {
                                declaredConstructor = cls2.getDeclaredConstructor(Joshi.class, Type[].class);
                                declaredConstructor.getClass();
                                actualTypeArguments.getClass();
                                objArr = new Object[]{joshi, actualTypeArguments};
                            } catch (NoSuchMethodException unused) {
                                declaredConstructor = cls2.getDeclaredConstructor(Type[].class);
                                declaredConstructor.getClass();
                                actualTypeArguments.getClass();
                                objArr = new Object[]{actualTypeArguments};
                            }
                        } else {
                            try {
                                declaredConstructor = cls2.getDeclaredConstructor(Joshi.class);
                                declaredConstructor.getClass();
                                objArr = new Object[]{joshi};
                            } catch (NoSuchMethodException unused2) {
                                declaredConstructor = cls2.getDeclaredConstructor(null);
                                declaredConstructor.getClass();
                                objArr = new Object[0];
                            }
                        }
                        declaredConstructor.setAccessible(true);
                        return ((JsonAdapter) declaredConstructor.newInstance(Arrays.copyOf(objArr, objArr.length))).nullSafe();
                    } catch (NoSuchMethodException e) {
                        e = e;
                        if (cls2 != null && !(type instanceof ParameterizedType)) {
                            TypeVariable<Class<?>>[] typeParameters = cls2.getTypeParameters();
                            typeParameters.getClass();
                            if (!(typeParameters.length == 0)) {
                                StringBuilder sb = new StringBuilder("Failed to find the generated JsonAdapter constructor for '");
                                sb.append(type);
                                String canonicalName = cls2.getCanonicalName();
                                sb.append("'. Suspiciously, the type was not parameterized but the target class '");
                                sb.append(canonicalName);
                                sb.append("' is generic. Consider using Types#newParameterizedType() to define these missing type variables.");
                                throw new RuntimeException(sb.toString(), e);
                            }
                        }
                        gha.l(type, e, "Failed to find the generated JsonAdapter constructor for ");
                        return null;
                    }
                } catch (NoSuchMethodException e2) {
                    e = e2;
                    cls2 = null;
                }
            } catch (ClassNotFoundException e3) {
                gha.l(type, e3, "Failed to find the generated JsonAdapter class for ");
            } catch (IllegalAccessException e4) {
                gha.l(type, e4, "Failed to access the generated JsonAdapter for ");
                return null;
            } catch (InstantiationException e5) {
                gha.l(type, e5, "Failed to instantiate the generated JsonAdapter for ");
                return null;
            } catch (InvocationTargetException e6) {
                rethrowCause(e6);
                throw null;
            }
        }
        return null;
    }

    @NotNull
    public static final Type getGenericSupertype(@NotNull Type type, @NotNull Class<?> cls, @NotNull Class<?> cls2) {
        type.getClass();
        cls.getClass();
        cls2.getClass();
        if (Intrinsics.b(cls2, cls)) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (Intrinsics.b(interfaces[i2], cls2)) {
                    Type type2 = cls.getGenericInterfaces()[i2];
                    type2.getClass();
                    return type2;
                }
                if (cls2.isAssignableFrom(interfaces[i2])) {
                    Type type3 = cls.getGenericInterfaces()[i2];
                    type3.getClass();
                    Class<?> cls3 = interfaces[i2];
                    cls3.getClass();
                    return getGenericSupertype(type3, cls3, cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (!cls.equals(Object.class)) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (Intrinsics.b(superclass, cls2)) {
                    Type genericSuperclass = cls.getGenericSuperclass();
                    genericSuperclass.getClass();
                    return genericSuperclass;
                }
                if (cls2.isAssignableFrom(superclass)) {
                    Type genericSuperclass2 = cls.getGenericSuperclass();
                    genericSuperclass2.getClass();
                    superclass.getClass();
                    return getGenericSupertype(genericSuperclass2, superclass, cls2);
                }
                superclass.getClass();
                cls = superclass;
            }
        }
        return cls2;
    }

    public static final boolean getHasNullable(@NotNull Annotation[] annotationArr) {
        annotationArr.getClass();
        for (Annotation annotation : annotationArr) {
            annotation.getClass();
            if (annotation.annotationType().getSimpleName().equals("Nullable")) {
                return true;
            }
        }
        return false;
    }

    public static final int getHashCodeOrZero(@Nullable Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    private static final String getKotlinMetadataClassName() {
        return "kotlin.Metadata";
    }

    public static final boolean isKotlin(@NotNull Class<?> cls) {
        cls.getClass();
        Class<? extends Annotation> cls2 = METADATA;
        return cls2 != null && cls.isAnnotationPresent(cls2);
    }

    public static final boolean isPlatformType(@NotNull Class<?> cls) {
        cls.getClass();
        String name = cls.getName();
        return d.y(name, "android.", false) || d.y(name, "androidx.", false) || d.y(name, "java.", false) || d.y(name, "javax.", false) || d.y(name, "kotlin.", false) || d.y(name, "kotlinx.", false) || d.y(name, "scala.", false);
    }

    @NotNull
    public static final String jsonName(@Nullable Json json, @NotNull String str) {
        str.getClass();
        if (json != null) {
            String strName = json.name();
            if (!"\u0000".equals(strName)) {
                return strName;
            }
        }
        return str;
    }

    @NotNull
    public static final <T> Constructor<T> lookupDefaultsConstructor(@NotNull Class<T> cls) {
        cls.getClass();
        if (DEFAULT_CONSTRUCTOR_MARKER == null) {
            j2b.h("DefaultConstructorMarker not on classpath. Make sure the Kotlin stdlib is on the classpath.");
            return null;
        }
        Constructor<T> constructorFindConstructor = findConstructor(cls);
        constructorFindConstructor.setAccessible(true);
        return constructorFindConstructor;
    }

    @NotNull
    public static final JsonDataException missingProperty(@Nullable String str, @Nullable String str2, @NotNull JsonReader jsonReader) {
        String string;
        jsonReader.getClass();
        String path = jsonReader.getPath();
        if (Intrinsics.b(str2, str)) {
            string = do3.j("Required value '", str, "' missing at ", path);
        } else {
            StringBuilder sbO = dv9.o("Required value '", str, "' (JSON name '", str2, "') missing at ");
            sbO.append(path);
            string = sbO.toString();
        }
        return new JsonDataException(string);
    }

    @NotNull
    public static final Type removeSubtypeWildcard(@NotNull Type type) {
        type.getClass();
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        lowerBounds.getClass();
        if (!(lowerBounds.length == 0)) {
            return type;
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        if (upperBounds.length != 1) {
            zg0.p("Failed requirement.");
            return null;
        }
        Type type2 = upperBounds[0];
        type2.getClass();
        return type2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Type resolve(Type type, Type type2, Class<?> cls, Collection<TypeVariable<?>> collection) {
        while (type instanceof TypeVariable) {
            if (collection.contains(type)) {
                return type;
            }
            collection.add(type);
            Type typeResolveTypeVariable = resolveTypeVariable(type2, cls, (TypeVariable) type);
            if (typeResolveTypeVariable == type) {
                return typeResolveTypeVariable;
            }
            type = typeResolveTypeVariable;
        }
        if (type instanceof Class) {
            Class cls2 = (Class) type;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                componentType.getClass();
                Type typeResolve = resolve(componentType, type2, cls, collection);
                return componentType == typeResolve ? type : _JoshiKotlinTypesExtensionsKt.asArrayType(typeResolve);
            }
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            genericComponentType.getClass();
            Type typeResolve2 = resolve(genericComponentType, type2, cls, collection);
            return genericComponentType == typeResolve2 ? type : _JoshiKotlinTypesExtensionsKt.asArrayType(typeResolve2);
        }
        if (!(type instanceof ParameterizedType)) {
            if (!(type instanceof WildcardType)) {
                return type;
            }
            WildcardType wildcardType = (WildcardType) type;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type type3 = lowerBounds[0];
                type3.getClass();
                Type typeResolve3 = resolve(type3, type2, cls, collection);
                return typeResolve3 != lowerBounds[0] ? Types.supertypeOf(typeResolve3) : type;
            }
            if (upperBounds.length != 1) {
                return type;
            }
            Type type4 = upperBounds[0];
            type4.getClass();
            Type typeResolve4 = resolve(type4, type2, cls, collection);
            return typeResolve4 != upperBounds[0] ? Types.subtypeOf(typeResolve4) : type;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type ownerType = parameterizedType.getOwnerType();
        Type typeResolve5 = ownerType != null ? resolve(ownerType, type2, cls, collection) : null;
        boolean z = typeResolve5 != ownerType;
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        int length = actualTypeArguments.length;
        for (int i2 = 0; i2 < length; i2++) {
            Type type5 = actualTypeArguments[i2];
            type5.getClass();
            Type typeResolve6 = resolve(type5, type2, cls, collection);
            if (typeResolve6 != actualTypeArguments[i2]) {
                if (!z) {
                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                    z = true;
                }
                actualTypeArguments[i2] = typeResolve6;
            }
        }
        if (!z) {
            return type;
        }
        ParameterizedTypeImpl.Companion companion = ParameterizedTypeImpl.INSTANCE;
        Type rawType = parameterizedType.getRawType();
        rawType.getClass();
        return companion.create(typeResolve5, rawType, (Type[]) Arrays.copyOf(actualTypeArguments, actualTypeArguments.length));
    }

    @NotNull
    public static final Type resolveTypeVariable(@NotNull Type type, @NotNull Class<?> cls, @NotNull TypeVariable<?> typeVariable) {
        type.getClass();
        cls.getClass();
        typeVariable.getClass();
        Class<?> clsDeclaringClassOf = declaringClassOf(typeVariable);
        if (clsDeclaringClassOf != null) {
            Type genericSupertype = getGenericSupertype(type, cls, clsDeclaringClassOf);
            if (genericSupertype instanceof ParameterizedType) {
                TypeVariable<Class<?>>[] typeParameters = clsDeclaringClassOf.getTypeParameters();
                typeParameters.getClass();
                Type type2 = ((ParameterizedType) genericSupertype).getActualTypeArguments()[oz.C(typeParameters, typeVariable)];
                type2.getClass();
                return type2;
            }
        }
        return typeVariable;
    }

    @NotNull
    public static final RuntimeException rethrowCause(@NotNull InvocationTargetException invocationTargetException) {
        invocationTargetException.getClass();
        Throwable targetException = invocationTargetException.getTargetException();
        if ((targetException instanceof RuntimeException) || (targetException instanceof Error)) {
            throw targetException;
        }
        throw new RuntimeException(targetException);
    }

    @NotNull
    public static final String toStringWithAnnotations(@NotNull Type type, @NotNull Set<? extends Annotation> set) {
        String str;
        type.getClass();
        set.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(type);
        if (set.isEmpty()) {
            str = " (with no annotations)";
        } else {
            str = " annotated " + set;
        }
        sb.append(str);
        return sb.toString();
    }

    @NotNull
    public static final String typeToString(@NotNull Type type) {
        type.getClass();
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static final boolean typesMatch(@NotNull Type type, @NotNull Type type2) {
        type.getClass();
        type2.getClass();
        return Types.equals(type, type2);
    }

    @NotNull
    public static final JsonDataException unexpectedNull(@NotNull String str, @NotNull String str2, @NotNull JsonReader jsonReader) {
        String string;
        str.getClass();
        str2.getClass();
        jsonReader.getClass();
        String path = jsonReader.getPath();
        if (Intrinsics.b(str2, str)) {
            string = do3.j("Non-null value '", str, "' was null at ", path);
        } else {
            StringBuilder sbO = dv9.o("Non-null value '", str, "' (JSON name '", str2, "') was null at ");
            sbO.append(path);
            string = sbO.toString();
        }
        return new JsonDataException(string);
    }

    private static /* synthetic */ void getMETADATA$annotations() {
    }

    @NotNull
    public static final String jsonName(@NotNull AnnotatedElement annotatedElement, @NotNull String str) {
        annotatedElement.getClass();
        str.getClass();
        return jsonName((Json) annotatedElement.getAnnotation(Json.class), str);
    }

    public static final <T> T knownNotNull(@Nullable T t) {
        return t;
    }

    public static final <T> void markNotNull(@Nullable T t) {
    }

    @NotNull
    public static final Type resolve(@NotNull Type type, @NotNull Type type2, @NotNull Class<?> cls) {
        type.getClass();
        type2.getClass();
        cls.getClass();
        return resolve(type, type2, cls, new LinkedHashSet());
    }
}
