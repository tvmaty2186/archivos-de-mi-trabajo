package com.google.android.gms.internal.consent_sdk;

import defpackage.j2b;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzrx {
    private static final zzrx zza = new zzrx();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzsb zzb = new zzrh();

    private zzrx() {
    }

    public static zzrx zza() {
        return zza;
    }

    public final zzsa zzb(Class cls) {
        byte[] bArr = zzqs.zzb;
        if (cls == null) {
            j2b.o("messageType");
            return null;
        }
        ConcurrentMap concurrentMap = this.zzc;
        zzsa zzsaVar = (zzsa) concurrentMap.get(cls);
        if (zzsaVar != null) {
            return zzsaVar;
        }
        zzsa zzsaVarZza = this.zzb.zza(cls);
        zzsa zzsaVar2 = (zzsa) concurrentMap.putIfAbsent(cls, zzsaVarZza);
        return zzsaVar2 != null ? zzsaVar2 : zzsaVarZza;
    }
}
