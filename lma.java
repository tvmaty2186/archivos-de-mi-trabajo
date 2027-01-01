package defpackage;

import com.google.common.reflect.c;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class lma {
    public static final lma b = new lma(new AtomicInteger());
    public final AtomicInteger a;

    public lma(AtomicInteger atomicInteger) {
        this.a = atomicInteger;
    }

    public final Type a(Type type) {
        type.getClass();
        if ((type instanceof Class) || (type instanceof TypeVariable)) {
            return type;
        }
        boolean z = type instanceof GenericArrayType;
        AtomicInteger atomicInteger = this.a;
        if (z) {
            return c.d(new lma(atomicInteger).a(((GenericArrayType) type).getGenericComponentType()));
        }
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type;
                return wildcardType.getLowerBounds().length == 0 ? b(wildcardType.getUpperBounds()) : type;
            }
            zg0.o("must have been one of the known types");
            return null;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Class cls = (Class) parameterizedType.getRawType();
        TypeVariable[] typeParameters = cls.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i2 = 0; i2 < actualTypeArguments.length; i2++) {
            actualTypeArguments[i2] = new kma(atomicInteger, typeParameters[i2]).a(actualTypeArguments[i2]);
        }
        lma lmaVar = new lma(atomicInteger);
        Type ownerType = parameterizedType.getOwnerType();
        return c.f(ownerType != null ? lmaVar.a(ownerType) : null, cls, actualTypeArguments);
    }

    public TypeVariable b(Type[] typeArr) {
        return c.e(lma.class, "capture#" + this.a.incrementAndGet() + "-of ? extends " + new a53(String.valueOf('&'), 2).g(Arrays.asList(typeArr)), typeArr);
    }
}
