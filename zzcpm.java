package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcpm implements zzipf {
    private final zzcoq zza;

    private zzcpm(zzcoq zzcoqVar) {
        this.zza = zzcoqVar;
    }

    public static zzcpm zza(zzcoq zzcoqVar) {
        return new zzcpm(zzcoqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        String strZze = this.zza.zze();
        zzipn.zzb(strZze);
        return strZze;
    }
}
