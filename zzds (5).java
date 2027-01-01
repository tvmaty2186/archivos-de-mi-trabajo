package com.google.android.gms.internal.pal;

import android.content.Context;
import android.content.pm.PackageInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzds implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzdu zzb;

    public zzds(zzdu zzduVar, int i2, boolean z) {
        this.zzb = zzduVar;
        this.zza = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzaf zzafVarZza;
        zzdu zzduVar = this.zzb;
        int i2 = this.zza;
        if (i2 > 0) {
            try {
                Thread.sleep(i2 * 1000);
            } catch (InterruptedException unused) {
            }
        }
        try {
            PackageInfo packageInfo = zzduVar.zza.getPackageManager().getPackageInfo(zzduVar.zza.getPackageName(), 0);
            Context context = zzduVar.zza;
            zzafVarZza = zzhf.zza(context, context.getPackageName(), Integer.toString(packageInfo.versionCode));
        } catch (Throwable unused2) {
            zzafVarZza = null;
        }
        this.zzb.zzm = zzafVarZza;
        if (this.zza < 4) {
            if (zzafVarZza != null && zzafVarZza.zzah() && !zzafVarZza.zzf().equals("0000000000000000000000000000000000000000000000000000000000000000") && zzafVarZza.zzai() && zzafVarZza.zze().zze() && zzafVarZza.zze().zza() != -2) {
                return;
            }
            this.zzb.zzo(this.zza + 1, true);
        }
    }
}
