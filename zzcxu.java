package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zzcxu extends zzddj {
    @Override // com.google.android.gms.internal.ads.zzddj
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    zzcxv zzh();

    zzcxu zzb(@Nullable zzfip zzfipVar);

    zzcxu zzc(@Nullable zzfjl zzfjlVar);

    zzcxu zzd(zzdpi zzdpiVar);

    zzcxu zze(zzcwn zzcwnVar);

    zzcxu zzf(zzeqx zzeqxVar);

    zzcxu zzg(zzcyq zzcyqVar);

    @Override // com.google.android.gms.internal.ads.zzddj
    /* bridge */ /* synthetic */ default zzddj zzi(@Nullable zzfip zzfipVar) {
        zzb(zzfipVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzddj
    /* bridge */ /* synthetic */ default zzddj zzj(@Nullable zzfjl zzfjlVar) {
        zzc(zzfjlVar);
        return this;
    }

    zzcxu zzk(zzest zzestVar);

    zzcxu zzl(zzddm zzddmVar);

    zzcxu zzm(zzdkc zzdkcVar);
}
