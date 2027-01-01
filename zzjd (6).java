package com.google.ads.interactivemedia.v3.internal;

import android.app.AppOpsManager$OnOpActiveChangedListener;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzjd implements AppOpsManager$OnOpActiveChangedListener {
    final /* synthetic */ zzje zza;

    public zzjd(zzje zzjeVar) {
        Objects.requireNonNull(zzjeVar);
        this.zza = zzjeVar;
    }

    public final void onOpActiveChanged(String str, int i2, String str2, boolean z) {
        zzje zzjeVar = this.zza;
        if (z) {
            zzjeVar.zze(System.currentTimeMillis());
            zzjeVar.zzh(true);
            return;
        }
        long jZzf = zzjeVar.zzf();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jZzf > 0 && jCurrentTimeMillis >= zzjeVar.zzf()) {
            zzjeVar.zzg(jCurrentTimeMillis - zzjeVar.zzf());
        }
        zzjeVar.zzh(false);
    }
}
