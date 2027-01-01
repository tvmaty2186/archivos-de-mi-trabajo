package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbvn implements zzche {
    final /* synthetic */ zzbus zza;
    final /* synthetic */ Object zzb;
    final /* synthetic */ zzcha zzc;
    final /* synthetic */ zzbvq zzd;

    public zzbvn(zzbvq zzbvqVar, zzbus zzbusVar, Object obj, zzcha zzchaVar) {
        this.zza = zzbusVar;
        this.zzb = obj;
        this.zzc = zzchaVar;
        Objects.requireNonNull(zzbvqVar);
        this.zzd = zzbvqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzche
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        com.google.android.gms.ads.internal.util.zze.zza("callJs > getEngine: Promise fulfilled");
        Object obj2 = this.zzb;
        zzcha zzchaVar = this.zzc;
        this.zzd.zzc(this.zza, (zzbuz) obj, obj2, zzchaVar);
    }
}
