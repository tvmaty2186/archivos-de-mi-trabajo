package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbcp implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzbcr zzb;

    public zzbcp(zzbcr zzbcrVar, int i2, boolean z) {
        this.zza = i2;
        Objects.requireNonNull(zzbcrVar);
        this.zzb = zzbcrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzazk zzazkVarZza;
        int i2 = this.zza;
        zzbcr zzbcrVar = this.zzb;
        if (i2 > 0) {
            try {
                Thread.sleep(i2 * 1000);
            } catch (InterruptedException unused) {
            }
        }
        try {
            Context context = zzbcrVar.zza;
            zzazkVarZza = zzgae.zza(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
        } catch (Throwable unused2) {
            zzazkVarZza = null;
        }
        zzbcr zzbcrVar2 = this.zzb;
        zzbcrVar2.zzs(zzazkVarZza);
        int i3 = this.zza;
        if (i3 < 4) {
            if (zzazkVarZza != null && zzazkVarZza.zzc() && !zzazkVarZza.zzd().equals("0000000000000000000000000000000000000000000000000000000000000000") && zzazkVarZza.zzi() && zzazkVarZza.zzj().zza() && zzazkVarZza.zzj().zzb() != -2) {
                return;
            }
            zzbcrVar2.zzp(i3 + 1, true);
        }
    }
}
