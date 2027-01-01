package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.internal.zzpl;
import com.google.ads.interactivemedia.v3.internal.zzuj;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzdf {
    final /* synthetic */ zzdg zza;
    private long zzb;
    private long zzc;
    private final zzuj zzd;

    public zzdf(zzdg zzdgVar) {
        Objects.requireNonNull(zzdgVar);
        this.zza = zzdgVar;
        this.zzb = 0L;
        this.zzc = 0L;
        this.zzd = zzuj.zze();
    }

    private static boolean zze(long j) {
        return j != 0;
    }

    public final void zza(long j) {
        if (zze(this.zzb)) {
            return;
        }
        this.zzb = j;
    }

    public final void zzb(long j) {
        if (zze(this.zzc)) {
            return;
        }
        this.zzc = j;
    }

    public final void zzc() {
        this.zzd.zza(zzpl.zzg(com.google.ads.interactivemedia.v3.api.player.zzb.zzd(this.zza.zzf(), this.zzb, this.zzc)));
    }

    public final /* synthetic */ zzuj zzd() {
        return this.zzd;
    }
}
