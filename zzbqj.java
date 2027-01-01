package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzbqj implements zzgvq {
    static final /* synthetic */ zzbqj zza = new zzbqj();

    private /* synthetic */ zzbqj() {
    }

    @Override // com.google.android.gms.internal.ads.zzgvq
    public final /* synthetic */ Object apply(Object obj) {
        Throwable th = (Throwable) obj;
        zzbqs zzbqsVar = zzbqr.zza;
        if (!((Boolean) zzblr.zzi.zze()).booleanValue()) {
            return "failure_click_attok";
        }
        com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "prepareClickUrl.attestation1");
        return "failure_click_attok";
    }
}
