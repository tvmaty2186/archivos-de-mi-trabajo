package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdqe implements zzipf {
    private final zzipo zza;

    private zzdqe(zzdqa zzdqaVar, zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzdqe zzc(zzdqa zzdqaVar, zzipo zzipoVar) {
        return new zzdqe(zzdqaVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdrm zzb() {
        zzdpy zzdpyVar = (zzdpy) this.zza.zzb();
        zzipn.zzb(zzdpyVar);
        return zzdpyVar;
    }
}
