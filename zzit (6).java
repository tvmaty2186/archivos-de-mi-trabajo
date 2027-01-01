package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzit implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zziv zzb;

    public zzit(zziv zzivVar, int i2, boolean z) {
        this.zza = i2;
        Objects.requireNonNull(zzivVar);
        this.zzb = zzivVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzba zzbaVarZza;
        int i2 = this.zza;
        zziv zzivVar = this.zzb;
        if (i2 > 0) {
            try {
                Thread.sleep(i2 * 1000);
            } catch (InterruptedException unused) {
            }
        }
        try {
            Context context = zzivVar.zza;
            zzbaVarZza = zznm.zza(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
        } catch (Throwable unused2) {
            zzbaVarZza = null;
        }
        zziv zzivVar2 = this.zzb;
        zzivVar2.zzs(zzbaVarZza);
        int i3 = this.zza;
        if (i3 < 4) {
            if (zzbaVarZza != null && zzbaVarZza.zza() && !zzbaVarZza.zzb().equals("0000000000000000000000000000000000000000000000000000000000000000") && zzbaVarZza.zzd() && zzbaVarZza.zze().zza() && zzbaVarZza.zze().zzb() != -2) {
                return;
            }
            zzivVar2.zzp(i3 + 1, true);
        }
    }
}
