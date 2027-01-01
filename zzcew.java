package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcew {
    private final Clock zza;
    private final zzceu zzb;

    public zzcew(Clock clock, zzceu zzceuVar) {
        this.zza = clock;
        this.zzb = zzceuVar;
    }

    public static zzcew zza(Context context) {
        return zzcfe.zzb(context).zza();
    }

    public final void zzb() {
        this.zzb.zza(-1, this.zza.currentTimeMillis());
    }

    public final void zzc(com.google.android.gms.ads.internal.client.zzfr zzfrVar) {
        this.zzb.zza(-1, this.zza.currentTimeMillis());
    }

    public final void zzd(int i2, long j) {
        this.zzb.zza(i2, j);
    }
}
