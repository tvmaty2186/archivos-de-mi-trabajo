package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfph implements zzipf {
    public static zzfph zza() {
        return zzfpg.zza;
    }

    public static zzher zzc() {
        zzher zzherVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgX)).booleanValue()) {
            zzherVar = zzcgv.zzc;
        } else {
            zzherVar = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgW)).booleanValue() ? zzcgv.zza : zzcgv.zzf;
        }
        zzipn.zzb(zzherVar);
        return zzherVar;
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzc();
    }
}
