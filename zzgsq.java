package com.google.android.gms.internal.ads;

import android.app.AppOpsManager$OnOpActiveChangedListener;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgsq implements AppOpsManager$OnOpActiveChangedListener {
    final /* synthetic */ zzgss zza;

    public zzgsq(zzgss zzgssVar) {
        Objects.requireNonNull(zzgssVar);
        this.zza = zzgssVar;
    }

    public final void onOpActiveChanged(String str, int i2, String str2, boolean z) {
        zzgss zzgssVar = this.zza;
        synchronized (zzgssVar) {
            try {
                if (z) {
                    zzgssVar.zzg(System.currentTimeMillis());
                    zzgssVar.zzj(true);
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (zzgssVar.zzh() > 0 && jCurrentTimeMillis >= zzgssVar.zzh()) {
                        zzgssVar.zzi(jCurrentTimeMillis - zzgssVar.zzh());
                    }
                    zzgssVar.zzj(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
