package io.adjoe.joshi;

import defpackage.gha;
import defpackage.gx8;
import defpackage.hd1;
import defpackage.ij6;
import defpackage.kd4;
import defpackage.oz;
import defpackage.zg0;
import io.adjoe.joshi.internal.GenericArrayTypeImpl;
import io.adjoe.joshi.internal.ParameterizedTypeImpl;
import io.adjoe.joshi.internal.Util;
import io.adjoe.joshi.internal.WildcardTypeImpl;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H\u0007J\u001c\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0007J\u001c\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0007J\u0014\u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\fH\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0007J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0016\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J(\u0010\u0017\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\fH\u0007J'\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a2\u0006\u0010\n\u001a\u00020\u00042\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0007¢\u0006\u0002\u0010\u001bJ)\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00042\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u001a\"\u00020\u0004H\u0007¢\u0006\u0002\u0010 J3\u0010!\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u001a\"\u00020\u0004H\u0007¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0007J\u0010\u0010'\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0007¨\u0006("}, d2 = {"Lio/adjoe/joshi/Types;", "", "()V", "arrayComponentType", "Ljava/lang/reflect/Type;", "type", "arrayOf", "Ljava/lang/reflect/GenericArrayType;", "componentType", "collectionElementType", "context", "contextRawType", "Ljava/lang/Class;", "equals", "", "a", "b", "generatedJsonAdapterName", "", "clazz", "className", "getGenericSuperclass", "getRawType", "getSupertype", "supertype", "mapKeyAndValueTypes", "", "(Ljava/lang/reflect/Type;Ljava/lang/Class;)[Ljava/lang/reflect/Type;", "newParameterizedType", "Ljava/lang/reflect/ParameterizedType;", "rawType", "typeArguments", "(Ljava/lang/reflect/Type;[Ljava/lang/reflect/Type;)Ljava/lang/reflect/ParameterizedType;", "newParameterizedTypeWithOwner", "ownerType", "(Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;[Ljava/lang/reflect/Type;)Ljava/lang/reflect/ParameterizedType;", "subtypeOf", "Ljava/lang/reflect/WildcardType;", "bound", "supertypeOf", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Types {

    @NotNull
    public static final Types INSTANCE = new Types();

    private Types() {
    }

    @Nullable
    public static final Type arrayComponentType(@NotNull Type type) {
        type.getClass();
        if (type instanceof GenericArrayType) {
            return ((GenericArrayType) type).getGenericComponentType();
        }
        if (type instanceof Class) {
            return ((Class) type).getComponentType();
        }
        return null;
    }

    @NotNull
    public static final GenericArrayType arrayOf(@NotNull Type componentType) {
        componentType.getClass();
        return GenericArrayTypeImpl.INSTANCE.create(componentType);
    }

    @NotNull
    public static final Type collectionElementType(@NotNull Type context, @NotNull Class<?> contextRawType) {
        context.getClass();
        contextRawType.getClass();
        Type supertype = getSupertype(context, contextRawType, Collection.class);
        if (supertype instanceof WildcardType) {
            supertype = ((WildcardType) supertype).getUpperBounds()[0];
        }
        if (!(supertype instanceof ParameterizedType)) {
            return Object.class;
        }
        Type type = ((ParameterizedType) supertype).getActualTypeArguments()[0];
        type.getClass();
        return type;
    }

    public static final boolean equals(@Nullable Type a, @Nullable Type b) {
        if (a == b) {
            return true;
        }
        int i2 = 0;
        if (a instanceof Class) {
            if (b instanceof GenericArrayType) {
                return equals(((Class) a).getComponentType(), ((GenericArrayType) b).getGenericComponentType());
            }
            if (b instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) b;
                if (Intrinsics.b(getRawType(a), parameterizedType.getRawType())) {
                    TypeVariable[] typeParameters = ((Class) a).getTypeParameters();
                    typeParameters.getClass();
                    ArrayList arrayList = new ArrayList();
                    int length = typeParameters.length;
                    while (i2 < length) {
                        Type[] bounds = typeParameters[i2].getBounds();
                        bounds.getClass();
                        hd1.s(oz.N(bounds), arrayList);
                        i2++;
                    }
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    actualTypeArguments.getClass();
                    return arrayList.equals(oz.N(actualTypeArguments));
                }
            }
            return a.equals(b);
        }
        if (a instanceof ParameterizedType) {
            if (b instanceof Class) {
                ParameterizedType parameterizedType2 = (ParameterizedType) a;
                if (Intrinsics.b(parameterizedType2.getRawType(), getRawType(b))) {
                    TypeVariable[] typeParameters2 = ((Class) b).getTypeParameters();
                    typeParameters2.getClass();
                    ArrayList arrayList2 = new ArrayList(typeParameters2.length);
                    for (TypeVariable typeVariable : typeParameters2) {
                        arrayList2.add(typeVariable.getBounds());
                    }
                    Object[][] objArr = (Object[][]) arrayList2.toArray(new Type[0][]);
                    objArr.getClass();
                    int length2 = 0;
                    for (Object[] objArr2 : objArr) {
                        length2 += objArr2.length;
                    }
                    ArrayList arrayList3 = new ArrayList(length2);
                    int length3 = objArr.length;
                    while (i2 < length3) {
                        hd1.t(arrayList3, objArr[i2]);
                        i2++;
                    }
                    Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
                    actualTypeArguments2.getClass();
                    return arrayList3.equals(oz.N(actualTypeArguments2));
                }
            }
            if (b instanceof ParameterizedType) {
                Type[] actualTypeArguments3 = a instanceof ParameterizedTypeImpl ? ((ParameterizedTypeImpl) a).typeArguments : ((ParameterizedType) a).getActualTypeArguments();
                Type[] actualTypeArguments4 = b instanceof ParameterizedTypeImpl ? ((ParameterizedTypeImpl) b).typeArguments : ((ParameterizedType) b).getActualTypeArguments();
                ParameterizedType parameterizedType3 = (ParameterizedType) a;
                ParameterizedType parameterizedType4 = (ParameterizedType) b;
                if (equals(parameterizedType3.getOwnerType(), parameterizedType4.getOwnerType()) && Intrinsics.b(parameterizedType3.getRawType(), parameterizedType4.getRawType()) && Arrays.equals(actualTypeArguments3, actualTypeArguments4)) {
                    return true;
                }
            }
        } else if (a instanceof GenericArrayType) {
            if (b instanceof Class) {
                return equals(((Class) b).getComponentType(), ((GenericArrayType) a).getGenericComponentType());
            }
            if (b instanceof GenericArrayType) {
                return equals(((GenericArrayType) a).getGenericComponentType(), ((GenericArrayType) b).getGenericComponentType());
            }
        } else if (a instanceof WildcardType) {
            if (b instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) a;
                WildcardType wildcardType2 = (WildcardType) b;
                if (Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds())) {
                    return true;
                }
            }
        } else if ((a instanceof TypeVariable) && (b instanceof TypeVariable)) {
            TypeVariable typeVariable2 = (TypeVariable) a;
            TypeVariable typeVariable3 = (TypeVariable) b;
            if (typeVariable2.getGenericDeclaration() == typeVariable3.getGenericDeclaration() && Intrinsics.b(typeVariable2.getName(), typeVariable3.getName())) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final String generatedJsonAdapterName(@NotNull Class<?> clazz) {
        clazz.getClass();
        if (clazz.getAnnotation(JsonClass.class) != null) {
            return generatedJsonAdapterName(clazz.getName());
        }
        zg0.p(ij6.m(clazz, "Class does not have a JsonClass annotation: "));
        return null;
    }

    @NotNull
    public static final Type getGenericSuperclass(@NotNull Type type) {
        type.getClass();
        Class<?> rawType = getRawType(type);
        Type genericSuperclass = rawType.getGenericSuperclass();
        genericSuperclass.getClass();
        return Util.resolve(genericSuperclass, type, rawType);
    }

    @NotNull
    public static final Class<?> getRawType(@Nullable Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            rawType.getClass();
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(getRawType(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return getRawType(((WildcardType) type).getUpperBounds()[0]);
        }
        gha.n("Expected a Class, ParameterizedType, or GenericArrayType, but <", type, "> is of type ", type != null ? type.getClass().getName().toString() : null);
        return null;
    }

    @NotNull
    public static final Type getSupertype(@NotNull Type context, @NotNull Class<?> contextRawType, @NotNull Class<?> supertype) {
        context.getClass();
        contextRawType.getClass();
        supertype.getClass();
        if (supertype.isAssignableFrom(contextRawType)) {
            return Util.resolve(Util.getGenericSupertype(context, contextRawType, supertype), context, contextRawType);
        }
        gx8.c();
        return null;
    }

    @NotNull
    public static final Type[] mapKeyAndValueTypes(@NotNull Type context, @NotNull Class<?> contextRawType) {
        context.getClass();
        contextRawType.getClass();
        if (context == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type supertype = getSupertype(context, contextRawType, Map.class);
        if (!(supertype instanceof ParameterizedType)) {
            return new Type[]{Object.class, Object.class};
        }
        Type[] actualTypeArguments = ((ParameterizedType) supertype).getActualTypeArguments();
        actualTypeArguments.getClass();
        return actualTypeArguments;
    }

    @NotNull
    public static final ParameterizedType newParameterizedType(@NotNull Type rawType, @NotNull Type... typeArguments) {
        rawType.getClass();
        typeArguments.getClass();
        if (!(typeArguments.length == 0)) {
            return ParameterizedTypeImpl.INSTANCE.create(null, rawType, (Type[]) Arrays.copyOf(typeArguments, typeArguments.length));
        }
        kd4.g(rawType, "Missing type arguments for ");
        return null;
    }

    @NotNull
    public static final ParameterizedType newParameterizedTypeWithOwner(@Nullable Type ownerType, @NotNull Type rawType, @NotNull Type... typeArguments) {
        rawType.getClass();
        typeArguments.getClass();
        if (!(typeArguments.length == 0)) {
            return ParameterizedTypeImpl.INSTANCE.create(ownerType, rawType, (Type[]) Arrays.copyOf(typeArguments, typeArguments.length));
        }
        kd4.g(rawType, "Missing type arguments for ");
        return null;
    }

    @NotNull
    public static final WildcardType subtypeOf(@NotNull Type bound) {
        bound.getClass();
        Type[] upperBounds = bound instanceof WildcardType ? ((WildcardType) bound).getUpperBounds() : new Type[]{bound};
        WildcardTypeImpl.Companion companion = WildcardTypeImpl.INSTANCE;
        upperBounds.getClass();
        return companion.create(upperBounds, Util.EMPTY_TYPE_ARRAY);
    }

    @NotNull
    public static final WildcardType supertypeOf(@NotNull Type bound) {
        bound.getClass();
        Type[] lowerBounds = bound instanceof WildcardType ? ((WildcardType) bound).getLowerBounds() : new Type[]{bound};
        WildcardTypeImpl.Companion companion = WildcardTypeImpl.INSTANCE;
        Type[] typeArr = {Object.class};
        lowerBounds.getClass();
        return companion.create(typeArr, lowerBounds);
    }

    @NotNull
    public static final String generatedJsonAdapterName(@NotNull String className) {
        className.getClass();
        return d.u(className, "$", "_", false).concat("JsonAdapter");
    }
}
