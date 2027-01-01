package com.google.android.gms.internal.ads;

import android.app.AppOpsManager$OnOpActiveChangedListener;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbcz implements AppOpsManager$OnOpActiveChangedListener {
    final /* synthetic */ zzbda zza;

    public zzbcz(zzbda zzbdaVar) {
        Objects.requireNonNull(zzbdaVar);
        this.zza = zzbdaVar;
    }

    public final void onOpActiveChanged(String str, int i2, String str2, boolean z) {
        zzbda zzbdaVar = this.zza;
        if (z) {
            zzbdaVar.zze(System.currentTimeMillis());
            zzbdaVar.zzh(true);
            return;
        }
        long jZzf = zzbdaVar.zzf();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jZzf > 0 && jCurrentTimeMillis >= zzbdaVar.zzf()) {
            zzbdaVar.zzg(jCurrentTimeMillis - zzbdaVar.zzf());
        }
        zzbdaVar.zzh(false);
    }
}
