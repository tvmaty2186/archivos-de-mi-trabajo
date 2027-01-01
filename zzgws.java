package com.google.android.gms.internal.ads;

import defpackage.ij6;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgws implements Serializable, zzgwr {
    final zzgwr zza;
    volatile transient boolean zzb;
    transient Object zzc;
    private final transient zzgwx zzd = new zzgwx();

    public zzgws(zzgwr zzgwrVar) {
        this.zza = zzgwrVar;
    }

    public final String toString() {
        Object objQ;
        if (this.zzb) {
            String strValueOf = String.valueOf(this.zzc);
            objQ = ij6.q(new StringBuilder(strValueOf.length() + 25), "<supplier that returned ", strValueOf, ">");
        } else {
            objQ = this.zza;
        }
        String string = objQ.toString();
        return ij6.q(new StringBuilder(string.length() + 19), "Suppliers.memoize(", string, ")");
    }

    @Override // com.google.android.gms.internal.ads.zzgwr
    public final Object zza() {
        if (!this.zzb) {
            synchronized (this.zzd) {
                try {
                    if (!this.zzb) {
                        Object objZza = this.zza.zza();
                        this.zzc = objZza;
                        this.zzb = true;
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
