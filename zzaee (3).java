package com.google.ads.interactivemedia.v3.internal;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaee {
    private static final zzaee zza = new zzaee();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzaen zzb = new zzadp();

    private zzaee() {
    }

    public static zzaee zza() {
        return zza;
    }

    public final zzaem zzb(Class cls) {
        zzadb.zza(cls, "messageType");
        ConcurrentMap concurrentMap = this.zzc;
        zzaem zzaemVar = (zzaem) concurrentMap.get(cls);
        if (zzaemVar != null) {
            return zzaemVar;
        }
        zzaem zzaemVarZza = this.zzb.zza(cls);
        zzadb.zza(cls, "messageType");
        zzaem zzaemVar2 = (zzaem) concurrentMap.putIfAbsent(cls, zzaemVarZza);
        return zzaemVar2 != null ? zzaemVar2 : zzaemVarZza;
    }
}
