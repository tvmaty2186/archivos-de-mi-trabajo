package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbu {
    private boolean zza;

    public final boolean zza() {
        return this.zza;
    }

    public final void zzb(Context context) {
        zzdd.zzb(context, "Application Context cannot be null");
        if (this.zza) {
            return;
        }
        this.zza = true;
        zzcl.zza().zzb(context);
        zzcc.zza().zzd(context);
        zzcy.zza(context);
        zzcz.zza(context);
        zzdc.zza(context);
        zzci.zza().zzc(context);
        zzcb.zza().zzc(context);
        zzcn.zza().zzb(context);
    }
}
