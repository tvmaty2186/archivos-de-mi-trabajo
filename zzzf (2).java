package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzzf implements zzabu {
    public long zza;
    public long zzb;

    @Nullable
    public zzabt zzc;

    @Nullable
    public zzzf zzd;

    public zzzf(long j, int i2) {
        zza(j, 65536);
    }

    public final void zza(long j, int i2) {
        zzgvz.zzh(this.zzc == null);
        this.zza = j;
        this.zzb = j + PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
    }

    public final int zzb(long j) {
        long j2 = j - this.zza;
        int i2 = this.zzc.zzb;
        return (int) j2;
    }

    public final zzzf zzc() {
        this.zzc = null;
        zzzf zzzfVar = this.zzd;
        this.zzd = null;
        return zzzfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzabu
    public final zzabt zzd() {
        zzabt zzabtVar = this.zzc;
        zzabtVar.getClass();
        return zzabtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzabu
    @Nullable
    public final zzabu zze() {
        zzzf zzzfVar = this.zzd;
        if (zzzfVar == null || zzzfVar.zzc == null) {
            return null;
        }
        return zzzfVar;
    }
}
