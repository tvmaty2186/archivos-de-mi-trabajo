package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfxu {
    private final zzfzo zza;
    private final String zzb;
    private final zzfwq zzc;
    private final String zzd = "Ad overlay";

    public zzfxu(View view, zzfwq zzfwqVar, @Nullable String str) {
        this.zza = new zzfzo(view);
        this.zzb = view.getClass().getCanonicalName();
        this.zzc = zzfwqVar;
    }

    public final zzfzo zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final zzfwq zzc() {
        return this.zzc;
    }

    public final String zzd() {
        return this.zzd;
    }
}
