package com.google.android.gms.internal.playcore_hsdp;

import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzi implements zzg {
    private final zzk zza = new zzk();
    private volatile zzg zzb;
    private Object zzc;

    public zzi(zzg zzgVar) {
        this.zzb = zzgVar;
    }

    public final String toString() {
        Object objH = this.zzb;
        if (objH == null) {
            objH = yz0.h("<supplier that returned ", String.valueOf(this.zzc), ">");
        }
        return yz0.h("Suppliers.memoize(", objH.toString(), ")");
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzg
    public final Object zza() {
        if (this.zzb != null) {
            synchronized (this.zza) {
                try {
                    if (this.zzb != null) {
                        Object objZza = this.zzb.zza();
                        this.zzc = objZza;
                        this.zzb = null;
                        return objZza;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.zzc;
    }
}
