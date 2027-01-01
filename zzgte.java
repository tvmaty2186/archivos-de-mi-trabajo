package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgte extends zzgtm {
    private String zza;
    private String zzb;

    @Override // com.google.android.gms.internal.ads.zzgtm
    public final zzgtm zza(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgtm
    public final zzgtm zzb(String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgtm
    public final zzgtn zzc() {
        return new zzgtf(this.zza, this.zzb, null);
    }
}
