package com.google.ads.interactivemedia.pal;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.pal.zzagc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzav {
    private final Handler zza;
    private final zzagc zzb;

    @Nullable
    private Runnable zzc;

    public zzav(Handler handler, zzagc zzagcVar) {
        this.zza = handler;
        this.zzb = zzagcVar;
    }

    public final void finalize() throws Throwable {
        zzd();
        super.finalize();
    }

    public final void zzc(Runnable runnable) {
        if (this.zzc != null) {
            return;
        }
        zzau zzauVar = new zzau(this, runnable);
        this.zzc = zzauVar;
        this.zza.postDelayed(zzauVar, this.zzb.zzd());
    }

    public final void zzd() {
        Runnable runnable = this.zzc;
        if (runnable == null) {
            return;
        }
        this.zza.removeCallbacks(runnable);
        this.zzc = null;
    }
}
