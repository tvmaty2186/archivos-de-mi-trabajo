package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzxt implements zzvq {
    @Override // com.google.ads.interactivemedia.v3.internal.zzvq
    public final zzvp zza(zzux zzuxVar, zzaaz zzaazVar) {
        Type genericComponentType;
        Type typeZzb = zzaazVar.zzb();
        if (typeZzb instanceof GenericArrayType) {
            genericComponentType = ((GenericArrayType) typeZzb).getGenericComponentType();
        } else {
            if (!(typeZzb instanceof Class)) {
                return null;
            }
            Class cls = (Class) typeZzb;
            if (!cls.isArray()) {
                return null;
            }
            genericComponentType = cls.getComponentType();
        }
        return new zzxu(zzuxVar, zzuxVar.zzb(zzaaz.zzc(genericComponentType)), zzwt.zzb(genericComponentType));
    }
}
