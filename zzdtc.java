package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzdtc implements zzhed {
    final /* synthetic */ zzdte zza;

    public zzdtc(zzdte zzdteVar) {
        Objects.requireNonNull(zzdteVar);
        this.zza = zzdteVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgF)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "omid native display exp");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final void zzb(List list) {
        try {
            zzcly zzclyVar = (zzcly) list.get(0);
            if (zzclyVar != null) {
                this.zza.zza(zzclyVar);
            }
        } catch (ClassCastException | IndexOutOfBoundsException e) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgF)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "omid native display exp");
            }
        }
    }
}
