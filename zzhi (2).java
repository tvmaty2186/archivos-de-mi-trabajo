package com.google.android.gms.internal.play_billing;

import defpackage.j2b;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhi {
    private static final zzhi zza = new zzhi();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzhm zzb = new zzgs();

    private zzhi() {
    }

    public static zzhi zza() {
        return zza;
    }

    public final zzhl zzb(Class cls) {
        byte[] bArr = zzga.zzb;
        if (cls == null) {
            j2b.o("messageType");
            return null;
        }
        ConcurrentMap concurrentMap = this.zzc;
        zzhl zzhlVar = (zzhl) concurrentMap.get(cls);
        if (zzhlVar != null) {
            return zzhlVar;
        }
        zzhl zzhlVarZza = this.zzb.zza(cls);
        zzhl zzhlVar2 = (zzhl) concurrentMap.putIfAbsent(cls, zzhlVarZza);
        return zzhlVar2 != null ? zzhlVar2 : zzhlVarZza;
    }
}
