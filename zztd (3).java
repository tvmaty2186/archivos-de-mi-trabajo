package com.google.ads.interactivemedia.v3.internal;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class zztd extends zzsr.zzf {
    private static final zzta zza;
    private static final zzua zzb = new zzua(zztd.class);
    volatile int remainingField;
    volatile Set<Throwable> seenExceptionsField = null;

    static {
        Throwable th;
        zzta zztcVar;
        byte[] bArr = null;
        try {
            zztcVar = new zztb(bArr);
            th = null;
        } catch (Throwable th2) {
            th = th2;
            zztcVar = new zztc(bArr);
        }
        zza = zztcVar;
        if (th != null) {
            zzb.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
    }

    public zztd(int i2) {
        this.remainingField = i2;
    }

    public final int zzy() {
        return zza.zza(this);
    }
}
