package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzma {
    private static final zzma zza = new zzma();
    private final ConcurrentMap<Class<?>, zzme<?>> zzc = new ConcurrentHashMap();
    private final zzmh zzb = new zzla();

    private zzma() {
    }

    public final <T> zzme<T> zza(Class<T> cls) {
        zzkj.zza(cls, "messageType");
        zzme<T> zzmeVarZza = (zzme) this.zzc.get(cls);
        if (zzmeVarZza == null) {
            zzmeVarZza = this.zzb.zza(cls);
            zzkj.zza(cls, "messageType");
            zzkj.zza(zzmeVarZza, "schema");
            zzme<T> zzmeVar = (zzme) this.zzc.putIfAbsent(cls, zzmeVarZza);
            if (zzmeVar != null) {
                return zzmeVar;
            }
        }
        return zzmeVarZza;
    }

    public static zzma zza() {
        return zza;
    }

    public final <T> zzme<T> zza(T t) {
        return zza((Class) t.getClass());
    }
}
