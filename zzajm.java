package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzajm {
    private long zza = C.TIME_UNSET;
    private long zzb = C.TIME_UNSET;
    private boolean zzc;

    @Nullable
    private zzx zzd;

    public final zzajm zza(long j) {
        this.zza = j;
        return this;
    }

    public final zzajm zzb(long j) {
        this.zzb = j;
        return this;
    }

    public final zzajm zzc(boolean z) {
        this.zzc = z;
        return this;
    }

    public final zzajm zzd(@Nullable zzx zzxVar) {
        this.zzd = zzxVar;
        return this;
    }

    public final zzajn zze() {
        return new zzajo(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
