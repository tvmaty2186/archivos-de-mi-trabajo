package com.google.ads.interactivemedia.v3.internal;

import defpackage.dv9;
import defpackage.j2b;
import defpackage.k5c;
import defpackage.zg0;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzaaz {
    private final Class zza;
    private final Type zzb;
    private final int zzc;

    public zzaaz() {
        Type genericSuperclass = zzaaz.class.getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == zzaaz.class) {
                Type typeZza = zzwt.zza(parameterizedType.getActualTypeArguments()[0]);
                if (!Objects.equals(System.getProperty("gson.allowCapturingTypeVariables"), "true")) {
                    zze(typeZza);
                }
                this.zzb = typeZza;
                this.zza = zzwt.zzb(typeZza);
                this.zzc = typeZza.hashCode();
                return;
            }
        } else if (genericSuperclass == zzaaz.class) {
            j2b.h("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#type-token-raw");
            throw null;
        }
        j2b.h("Must only create direct subclasses of TypeToken");
        throw null;
    }

    public static zzaaz zzc(Type type) {
        return new zzaaz(type);
    }

    public static zzaaz zzd(Class cls) {
        return new zzaaz(cls);
    }

    private static void zze(Type type) {
        if (type instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type;
            String name = typeVariable.getName();
            String strValueOf = String.valueOf(typeVariable.getGenericDeclaration());
            StringBuilder sb = new StringBuilder(strValueOf.length() + k5c.d(94, name) + 88);
            dv9.x(sb, "TypeToken type argument must not contain a type variable; captured type variable ", name, " declared by ", strValueOf);
            zg0.s(sb, "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#typetoken-type-variable");
            return;
        }
        if (type instanceof GenericArrayType) {
            zze(((GenericArrayType) type).getGenericComponentType());
            return;
        }
        int i2 = 0;
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type ownerType = parameterizedType.getOwnerType();
            if (ownerType != null) {
                zze(ownerType);
            }
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            while (i2 < length) {
                zze(actualTypeArguments[i2]);
                i2++;
            }
            return;
        }
        if (!(type instanceof WildcardType)) {
            if (type != null) {
                return;
            }
            zg0.p("TypeToken captured `null` as type argument; probably a compiler / runtime bug");
            return;
        }
        WildcardType wildcardType = (WildcardType) type;
        for (Type type2 : wildcardType.getLowerBounds()) {
            zze(type2);
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        int length2 = upperBounds.length;
        while (i2 < length2) {
            zze(upperBounds[i2]);
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzaaz) && zzwt.zzc(this.zzb, ((zzaaz) obj).zzb);
    }

    public final int hashCode() {
        return this.zzc;
    }

    public final String toString() {
        return zzwt.zzd(this.zzb);
    }

    public final Class zza() {
        return this.zza;
    }

    public final Type zzb() {
        return this.zzb;
    }

    private zzaaz(Type type) {
        Objects.requireNonNull(type);
        Type typeZza = zzwt.zza(type);
        this.zzb = typeZza;
        this.zza = zzwt.zzb(typeZza);
        this.zzc = typeZza.hashCode();
    }
}
