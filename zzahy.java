package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzahy implements zzagr {
    private final long zzb;
    private final zzagr zzc;

    public zzahy(long j, zzagr zzagrVar) {
        this.zzb = j;
        this.zzc = zzagrVar;
    }

    public final /* synthetic */ long zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzagr
    public final zzaia zzt(int i2, int i3) {
        return this.zzc.zzt(i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzagr
    public final void zzw() {
        this.zzc.zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzagr
    public final void zzx(zzahr zzahrVar) {
        this.zzc.zzx(new zzahx(this, zzahrVar, zzahrVar));
    }
}
