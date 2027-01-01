package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfgf implements zzipf {
    private final zzfga zza;

    private zzfgf(zzfga zzfgaVar) {
        this.zza = zzfgaVar;
    }

    public static zzfgf zzc(zzfga zzfgaVar) {
        return new zzfgf(zzfgaVar);
    }

    public static String zzd(zzfga zzfgaVar) {
        String strZze = zzfgaVar.zze();
        zzipn.zzb(strZze);
        return strZze;
    }

    public final String zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
