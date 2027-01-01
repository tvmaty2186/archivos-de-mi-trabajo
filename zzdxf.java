package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdxf implements zzipf {
    private final zzipo zza;

    private zzdxf(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzdxf zza(zzipo zzipoVar) {
        return new zzdxf(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzbiw.zza.EnumC0158zza enumC0158zza = ((zzddt) this.zza).zza().zzp.zza == 3 ? zzbiw.zza.EnumC0158zza.REWARDED_INTERSTITIAL : zzbiw.zza.EnumC0158zza.REWARD_BASED_VIDEO_AD;
        zzipn.zzb(enumC0158zza);
        return enumC0158zza;
    }
}
