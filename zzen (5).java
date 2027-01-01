package com.google.android.gms.internal.pal;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzen implements Callable {
    private final zzdu zza;
    private final zzr zzb;

    public zzen(zzdu zzduVar, zzr zzrVar) {
        this.zza = zzduVar;
        this.zzb = zzrVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        if (this.zza.zzl() != null) {
            this.zza.zzl().get();
        }
        zzaf zzafVarZzc = this.zza.zzc();
        if (zzafVarZzc == null) {
            return null;
        }
        try {
            synchronized (this.zzb) {
                try {
                    zzr zzrVar = this.zzb;
                    byte[] bArrZzas = zzafVarZzc.zzas();
                    zzrVar.zzam(bArrZzas, 0, bArrZzas.length, zzacm.zza());
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        } catch (zzadi | NullPointerException unused) {
            return null;
        }
    }
}
