package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcut implements zzhed {
    final /* synthetic */ zzcva zza;

    public zzcut(zzcva zzcvaVar) {
        Objects.requireNonNull(zzcvaVar);
        this.zza = zzcvaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcva zzcvaVar = this.zza;
        zzcvaVar.zzu().zzb(zzcvaVar.zzt().zza(zzcvaVar.zzr(), zzcvaVar.zzs(), false, "", (String) obj, zzcvaVar.zzs().zzc, null, null), true == com.google.android.gms.ads.internal.zzt.zzh().zzt(zzcvaVar.zzq()) ? 2 : 1);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
    }
}
