package com.google.ads.interactivemedia.v3.internal;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzjo implements Callable {
    private final zziv zza;
    private final zzad zzb;

    public zzjo(zziv zzivVar, zzad zzadVar) {
        this.zza = zzivVar;
        this.zzb = zzadVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zziv zzivVar = this.zza;
        if (zzivVar.zzm() != null) {
            zzivVar.zzm().get();
        }
        zzba zzbaVarZzl = zzivVar.zzl();
        if (zzbaVarZzl == null) {
            return null;
        }
        try {
            zzad zzadVar = this.zzb;
            synchronized (zzadVar) {
                try {
                    byte[] bArrZzaq = zzbaVarZzl.zzaq();
                    zzadVar.zzan(bArrZzaq, 0, bArrZzaq.length, zzace.zza());
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        } catch (zzadd | NullPointerException unused) {
            return null;
        }
    }
}
