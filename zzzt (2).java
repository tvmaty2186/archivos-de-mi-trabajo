package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzzt implements zzzm {
    private final zzzm zza;
    private final long zzb;

    public zzzt(zzzm zzzmVar, long j) {
        this.zza = zzzmVar;
        this.zzb = j;
    }

    public final zzzm zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final boolean zzc() {
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final void zzd() throws IOException {
        this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final int zze(zzme zzmeVar, zzjc zzjcVar, int i2) {
        int iZze = this.zza.zze(zzmeVar, zzjcVar, i2);
        if (iZze != -4) {
            return iZze;
        }
        zzjcVar.zzd += this.zzb;
        return -4;
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final int zzf(long j) {
        return this.zza.zzf(j - this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final int zzg() {
        return this.zza.zzg();
    }
}
