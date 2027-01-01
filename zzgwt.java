package com.google.android.gms.internal.ads;

import defpackage.ij6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgwt implements zzgwr {
    private final zzgwx zza = new zzgwx();
    private volatile zzgwr zzb;
    private Object zzc;

    public zzgwt(zzgwr zzgwrVar) {
        this.zzb = zzgwrVar;
    }

    public final String toString() {
        Object objQ = this.zzb;
        if (objQ == null) {
            String strValueOf = String.valueOf(this.zzc);
            objQ = ij6.q(new StringBuilder(strValueOf.length() + 25), "<supplier that returned ", strValueOf, ">");
        }
        String string = objQ.toString();
        return ij6.q(new StringBuilder(string.length() + 19), "Suppliers.memoize(", string, ")");
    }

    @Override // com.google.android.gms.internal.ads.zzgwr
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
