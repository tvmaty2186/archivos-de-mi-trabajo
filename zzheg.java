package com.google.android.gms.internal.ads;

import defpackage.ij6;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzheg extends zzhcz.zzf implements Runnable {
    private zu5 zza;

    public zzheg(zu5 zu5Var) {
        this.zza = zu5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zu5 zu5Var = this.zza;
        if (zu5Var != null) {
            zzk(zu5Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcz
    public final void zzc() {
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhcz
    public final String zzd() {
        zu5 zu5Var = this.zza;
        if (zu5Var == null) {
            return null;
        }
        String string = zu5Var.toString();
        return ij6.q(new StringBuilder(string.length() + 11), "delegate=[", string, "]");
    }
}
