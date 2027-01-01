package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhee implements Runnable {
    final zu5 zza;
    final zzhed zzb;

    public zzhee(zu5 zu5Var, zzhed zzhedVar) {
        this.zza = zu5Var;
        this.zzb = zzhedVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thZza;
        zu5 zu5Var = this.zza;
        if ((zu5Var instanceof zzhfm) && (thZza = zzhfn.zza((zzhfm) zu5Var)) != null) {
            this.zzb.zza(thZza);
            return;
        }
        try {
            this.zzb.zzb(zzheh.zzt(zu5Var));
        } catch (ExecutionException e) {
            this.zzb.zza(e.getCause());
        } catch (Throwable th) {
            this.zzb.zza(th);
        }
    }

    public final String toString() {
        zzgvv zzgvvVarZzb = zzgvw.zzb(this);
        zzgvvVarZzb.zza(this.zzb);
        return zzgvvVarZzb.toString();
    }
}
