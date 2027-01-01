package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzday implements com.google.android.gms.ads.internal.client.zza {
    private final zzdbc zza;
    private final zzfmj zzb;

    public zzday(zzdbc zzdbcVar, zzfmj zzfmjVar) {
        this.zza = zzdbcVar;
        this.zzb = zzfmjVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        this.zza.zza(this.zzb.zzg);
    }
}
